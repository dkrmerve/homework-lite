package com.example.homeworklite.event;

import com.example.homeworklite.employee.Employee;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "events", indexes = {
        @Index(name = "idx_events_emp_time", columnList = "employee_id,timestamp")
})
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EventType type;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    protected Event() {}

    public Event(Employee employee, EventType type, LocalDateTime timestamp) {
        this.employee = employee;
        this.type = type;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public Employee getEmployee() { return employee; }
    public EventType getType() { return type; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
