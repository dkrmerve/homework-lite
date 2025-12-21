package com.example.homeworklite.employee;

import com.example.homeworklite.employee.dto.EmployeeCreateRequest;
import com.example.homeworklite.employee.dto.EmployeeResponse;
import com.example.homeworklite.employee.dto.EmployeeUpdateRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@Validated
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping("/employee")
    public ResponseEntity<EmployeeResponse> create(@Valid @RequestBody EmployeeCreateRequest req) {
        EmployeeResponse created = service.create(req);
        return ResponseEntity.created(URI.create("/employee/" + created.getId())).body(created);
    }

    @GetMapping("/employee/{id}")
    public EmployeeResponse get(@PathVariable long id) {
        return service.get(id);
    }

    @GetMapping("/employees")
    public List<EmployeeResponse> getAll() {
        return service.getAll();
    }

    @PutMapping("/employee/{id}")
    public EmployeeResponse update(@PathVariable long id, @Valid @RequestBody EmployeeUpdateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/employee/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}