package com.example.homeworklite.employee;

import com.example.homeworklite.event.EventService;
import com.example.homeworklite.event.EventType;
import com.example.homeworklite.employee.dto.EmployeeCreateRequest;
import com.example.homeworklite.employee.dto.EmployeeResponse;
import com.example.homeworklite.employee.dto.EmployeeUpdateRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.homeworklite.common.NotFoundException;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private static final DateTimeFormatter CREATED_AT_FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
    private static final ZoneId ISTANBUL = ZoneId.of("Europe/Istanbul");

    private final EmployeeRepository employeeRepository;
    private final EventService eventService;

    public EmployeeService(EmployeeRepository employeeRepository, EventService eventService) {
        this.employeeRepository = employeeRepository;
        this.eventService = eventService;
    }

    @Transactional
    public EmployeeResponse create(EmployeeCreateRequest req) {
        Employee emp = new Employee();
        emp.setName(req.getName());
        emp.setRole(req.getRole());

        Employee saved = employeeRepository.save(emp);

        eventService.log(saved, EventType.POST);

        return toResponse(saved);
    }

    /**
     * GET also logs an Event, so this must NOT be read-only.
     */
    @Transactional
    public EmployeeResponse get(long id) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Employee not found: " + id));

        eventService.log(emp, EventType.GET);

        return toResponse(emp);
    }

    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAll() {
        return employeeRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public EmployeeResponse update(long id, EmployeeUpdateRequest req) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Employee not found: " + id));

        emp.setName(req.getName());
        emp.setRole(req.getRole());

        // no need to call save; JPA dirty checking will flush
        eventService.log(emp, EventType.PUT);

        return toResponse(emp);
    }

    /**
     * IMPORTANT:
     * - use entity delete (not deleteById)
     * - make sure Employee has cascade+orphanRemoval for events
     */
    @Transactional
    public void delete(long id) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Employee not found: " + id));

        // optional: you can log DELETE, but note:
        // if you keep FK with ON DELETE CASCADE, this event will also be deleted together with employee.
        // Still OK for homework.
        eventService.log(emp, EventType.DELETE);

        employeeRepository.delete(emp);
    }

    private EmployeeResponse toResponse(Employee e) {
        String createdAtStr = null;

        LocalDateTime createdAt = e.getCreatedAt();
        if (createdAt != null) {
           createdAtStr = createdAt.format(CREATED_AT_FMT);
        }

        return new EmployeeResponse(
                e.getId(),
                e.getName(),
                e.getRole(),
                createdAtStr
        );
    }
}
