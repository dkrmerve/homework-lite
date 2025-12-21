package com.example.homeworklite.event.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.List;

public class GraphMetaResponse {

    private List<Long> employeeIds;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm", timezone = "Europe/Istanbul")
    private LocalDateTime from;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm", timezone = "Europe/Istanbul")
    private LocalDateTime to;

    private TimeBucket bucket;
    private String contentType;

    public GraphMetaResponse(List<Long> employeeIds, LocalDateTime from, LocalDateTime to, TimeBucket bucket, String contentType) {
        this.employeeIds = employeeIds;
        this.from = from;
        this.to = to;
        this.bucket = bucket;
        this.contentType = contentType;
    }

    public List<Long> getEmployeeIds() { return employeeIds; }
    public LocalDateTime getFrom() { return from; }
    public LocalDateTime getTo() { return to; }
    public TimeBucket getBucket() { return bucket; }
    public String getContentType() { return contentType; }
}
