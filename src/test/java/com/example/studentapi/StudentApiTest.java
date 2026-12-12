package com.example.studentapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentApiTest {
    @Autowired MockMvc mvc;
    private static final String BASE = "/api/students";
    private static final String JSON = "application/json";
    private static final String BODY = """
            {"id":101,"name":"Rahim Ahmed","email":"rahim@gmail.com","department":"CSE","semester":"5th"}
            """;

    @Test
    void studentLifecycle() throws Exception {
        String path = BASE + "/101";
        mvc.perform(post(BASE).contentType(JSON).content(BODY))
                .andExpect(status().isCreated()).andExpect(content().json(BODY));
        mvc.perform(post(BASE).contentType(JSON).content(BODY)).andExpect(status().isConflict());
        mvc.perform(get(BASE)).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value(101));
        mvc.perform(get(path)).andExpect(status().isOk()).andExpect(content().json(BODY));
        mvc.perform(put(path).contentType(JSON).content(BODY.replace("5th", "6th")))
                .andExpect(status().isOk()).andExpect(jsonPath("$.semester").value("6th"));
        mvc.perform(get(path)).andExpect(jsonPath("$.semester").value("6th"));
        mvc.perform(delete(path)).andExpect(status().isNoContent());
        mvc.perform(get(path)).andExpect(status().isNotFound());
        mvc.perform(put(path).contentType(JSON).content(BODY)).andExpect(status().isNotFound());
        mvc.perform(delete(path)).andExpect(status().isNotFound());
    }

    @Test
    void rejectsInvalidInput() throws Exception {
        mvc.perform(post(BASE).contentType(JSON).content(BODY.replace("@", "")))
                .andExpect(status().isBadRequest());
        mvc.perform(put(BASE + "/102").contentType(JSON).content(BODY))
                .andExpect(status().isBadRequest());
    }
}
