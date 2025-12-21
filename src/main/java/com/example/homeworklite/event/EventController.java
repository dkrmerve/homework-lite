package com.example.homeworklite.event;

import com.example.homeworklite.event.dto.GraphMetaResponse;
import com.example.homeworklite.event.dto.GraphRequest;
import com.example.homeworklite.graph.GraphService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@Validated
@RequestMapping("/events")
public class EventController {

    private final GraphService graphService;

    public EventController(GraphService graphService) {
        this.graphService = graphService;
    }

    @PostMapping("/graph")
    public GraphMetaResponse graphMeta(@Valid @RequestBody GraphRequest req) {
        return new GraphMetaResponse(req.getEmpIds(), req.getFrom(), req.getTo(), req.getBucket(), "image/png");
    }

    @PostMapping(value = "/graph/image", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> graphImage(@Valid @RequestBody GraphRequest req) {
        byte[] png = graphService.buildGraphPng(req.getEmpIds(), req.getFrom(), req.getTo(), req.getBucket());
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(png);
    }
}
