package com.practice.employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {
 @Autowired MockMvc mockMvc;
 @Test void returnsEmployees() throws Exception { mockMvc.perform(get("/api/employees")).andExpect(status().isOk()).andExpect(jsonPath("$[0].name").value("Asha")); }
 @Test void unknownEmployeeReturns404() throws Exception { mockMvc.perform(get("/api/employees/999")).andExpect(status().isNotFound()); }
}
