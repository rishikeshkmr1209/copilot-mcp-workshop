package com.example.calculator.controller;

import com.example.calculator.dto.CalculateRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = CalculatorController.class)
public class CalculatorControllerTest {
    @Autowired
    private MockMvc mvc;

    @MockBean
    private com.example.calculator.service.CalculatorService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void calculate_add_returnsResult() throws Exception {
        given(service.calculate(anyString(), anyDouble(), anyDouble())).willReturn(7.0);

        CalculateRequest req = new CalculateRequest();
        req.setOperation("add");
        req.setOperand1(3.0);
        req.setOperand2(4.0);

        mvc.perform(post("/api/v1/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(7.0));
    }

}
