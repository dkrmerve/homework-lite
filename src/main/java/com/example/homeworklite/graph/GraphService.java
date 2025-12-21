package com.example.homeworklite.graph;

import com.example.homeworklite.event.Event;
import com.example.homeworklite.event.EventRepository;
import com.example.homeworklite.event.dto.TimeBucket;
import org.knowm.xchart.CategoryChart;
import org.knowm.xchart.CategoryChartBuilder;
import org.knowm.xchart.BitmapEncoder;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class GraphService {

    private static final DateTimeFormatter LABEL = DateTimeFormatter.ofPattern("dd-MM HH:mm");

    private final EventRepository events;

    public GraphService(EventRepository events) {
        this.events = events;
    }

    public byte[] buildGraphPng(List<Long> empIds, LocalDateTime from, LocalDateTime to, TimeBucket bucket) {
        List<Event> list = events.findForGraph(empIds, from, to);

        Map<LocalDateTime, Integer> counts = aggregate(list, from, to, bucket);

        List<String> x = new ArrayList<>();
        List<Integer> y = new ArrayList<>();

        for (Map.Entry<LocalDateTime, Integer> e : counts.entrySet()) {
            x.add(e.getKey().format(LABEL));
            y.add(e.getValue());
        }

        if (y.isEmpty()) {
            x = List.of(from.format(LABEL));
            y = List.of(0);
        }

        CategoryChart chart = new CategoryChartBuilder()
                .width(900)
                .height(420)
                .title("Employee Events")
                .xAxisTitle("Time")
                .yAxisTitle("Count")
                .build();

        chart.addSeries("events", x, y);

        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            BitmapEncoder.saveBitmap(chart, out, BitmapEncoder.BitmapFormat.PNG);
            return out.toByteArray();
        } catch (Exception ex) {
            throw new IllegalStateException("Graph generation failed", ex);
        }
    }

    private Map<LocalDateTime, Integer> aggregate(List<Event> eventsList,
                                                  LocalDateTime from,
                                                  LocalDateTime to,
                                                  TimeBucket bucket) {
        Map<LocalDateTime, Integer> map = new TreeMap<>();
        LocalDateTime cursor = normalize(from, bucket);
        LocalDateTime end = normalize(to, bucket);

        while (!cursor.isAfter(end)) {
            map.put(cursor, 0);
            cursor = step(cursor, bucket);
        }

        for (Event e : eventsList) {
            LocalDateTime key = normalize(e.getTimestamp(), bucket);
            map.computeIfPresent(key, (k, v) -> v + 1);
        }
        return map;
    }

    private LocalDateTime normalize(LocalDateTime dt, TimeBucket bucket) {
        if (bucket == TimeBucket.DAY) {
            return dt.toLocalDate().atStartOfDay();
        }
        return dt.withMinute(0).withSecond(0).withNano(0);
    }

    private LocalDateTime step(LocalDateTime dt, TimeBucket bucket) {
        return bucket == TimeBucket.DAY ? dt.plusDays(1) : dt.plusHours(1);
    }
}
