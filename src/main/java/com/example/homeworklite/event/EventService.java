package com.example.homeworklite.event;

import com.example.homeworklite.employee.Employee;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EventService {

    private final EventRepository events;

    public EventService(EventRepository events) {
        this.events = events;
    }

    public void log(Employee employee, EventType type) {
        events.save(new Event(employee, type, LocalDateTime.now()));
    }
}
