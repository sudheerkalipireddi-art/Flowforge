package com.flowforge.pipeline;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb;MODE=PostgreSQL",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class JobConfigApiTest {

    @Autowired
    MockMvc mvc;

    private static final String VALID = """
            {"name":"build","pipelineId":"p1","command":"mvn package","timeoutSeconds":600,"maxRetries":2}
            """;

    @Test
    void createsJobConfig() throws Exception {
        mvc.perform(post("/api/v1/job-configs").contentType(MediaType.APPLICATION_JSON).content(VALID))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.version").value(1));
    }

    @Test
    void rejectsInvalidRequest() throws Exception {
        String invalid = """
                {"name":"","pipelineId":"p1","command":"x","timeoutSeconds":0,"maxRetries":99}
                """;
        mvc.perform(post("/api/v1/job-configs").contentType(MediaType.APPLICATION_JSON).content(invalid))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").exists());
    }

    @Test
    void returns404ForUnknownId() throws Exception {
        mvc.perform(get("/api/v1/job-configs/9999"))
                .andExpect(status().isNotFound());
    }
}
