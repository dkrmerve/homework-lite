package com.example.homeworklite;

import com.example.homeworklite.employee.dto.EmployeeCreateRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class GraphEndpointIT {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;

    @Test
    void graph_meta_and_image_should_work() throws Exception {
        long empId = createEmployee("Merve", "Backend Engineer");

        mockMvc.perform(get("/employee/" + empId).with(httpBasic("user","user")))
                .andExpect(status().isOk());

        Map<String, Object> req = Map.of(
                "empIds", new long[]{empId},
                "from", "01-12-2025 00:00",
                "to", "20-12-2025 23:59",
                "bucket", "DAY"
        );

        mockMvc.perform(post("/events/graph")
                        .with(httpBasic("user","user"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employeeIds", hasSize(1)))
                .andExpect(jsonPath("$.bucket", is("DAY")))
                .andExpect(jsonPath("$.contentType", is("image/png")));

        MvcResult imageResult = mockMvc.perform(post("/events/graph/image")
                        .with(httpBasic("user","user"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.IMAGE_PNG))
                .andReturn();

        byte[] bytes = imageResult.getResponse().getContentAsByteArray();
        assertTrue(bytes.length > 0, "PNG response must not be empty");

    }

    private long createEmployee(String name, String role) throws Exception {
        EmployeeCreateRequest req = new EmployeeCreateRequest();
        req.setName(name);
        req.setRole(role);

        String json = mockMvc.perform(post("/employee")
                        .with(httpBasic("user","user"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        Map<?,?> map = objectMapper.readValue(json, Map.class);
        return ((Number) map.get("id")).longValue();
    }
}
