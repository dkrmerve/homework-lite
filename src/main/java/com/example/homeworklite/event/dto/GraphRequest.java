package com.example.homeworklite.event.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

public class GraphRequest {

    @NotEmpty
    private List<Long> empIds;

    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm", timezone = "Europe/Istanbul")
    private LocalDateTime from;

    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm", timezone = "Europe/Istanbul")
    private LocalDateTime to;

    @NotNull
    private TimeBucket bucket;

    public List<Long> getEmpIds() { return empIds; }
    public LocalDateTime getFrom() { return from; }
    public LocalDateTime getTo() { return to; }
    public TimeBucket getBucket() { return bucket; }

    public void setEmpIds(List<Long> empIds) { this.empIds = empIds; }
    public void setFrom(LocalDateTime from) { this.from = from; }
    public void setTo(LocalDateTime to) { this.to = to; }
    public void setBucket(TimeBucket bucket) { this.bucket = bucket; }
}
