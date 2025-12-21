package com.example.homeworklite.employee.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

public class EmployeeResponse {

    private long id;
    private String name;
    private String role;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm", timezone = "Europe/Istanbul")
    private String createdAt;

    public EmployeeResponse(long id, String name, String role, String createdAt) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.createdAt = createdAt;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public String getCreatedAt() { return createdAt; }
}
