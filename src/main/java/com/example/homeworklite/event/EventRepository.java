package com.example.homeworklite.event;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    @Query("select e from Event e where e.employee.id in :empIds and e.timestamp between :from and :to")
    List<Event> findForGraph(List<Long> empIds, LocalDateTime from, LocalDateTime to);
}
