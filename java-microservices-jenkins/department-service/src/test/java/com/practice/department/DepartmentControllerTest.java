package com.practice.department;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(DepartmentController.class)
class DepartmentControllerTest {
 @Autowired MockMvc mockMvc;
 @Test void returnsDepartments() throws Exception { mockMvc.perform(get("/api/departments")).andExpect(status().isOk()).andExpect(jsonPath("$[0].name").value("Engineering")); }
 @Test void unknownDepartmentReturns404() throws Exception { mockMvc.perform(get("/api/departments/999")).andExpect(status().isNotFound()); }
}
