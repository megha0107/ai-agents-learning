package com.megha.todo.controller;

import com.megha.todo.model.Todo;
import com.megha.todo.service.TodoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class TodoControllerTest {
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new TodoController(new TodoService()))
                .build();
    }

    @Test
    void createAndGetTodo() throws Exception {
        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Learn Spring Boot\",\"done\":false}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Learn Spring Boot"))
                .andExpect(jsonPath("$.done").value(false));

        mockMvc.perform(get("/todos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Learn Spring Boot"));
    }

    @Test
    void getTodosReturnsTodoList() throws Exception {
        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"First\",\"done\":false}"))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/todos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("First"));
    }

    @Test
    void updateTodo() throws Exception {
        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Old\",\"done\":false}"))
                .andExpect(status().isCreated());

        mockMvc.perform(put("/todos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Done\",\"done\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Done"))
                .andExpect(jsonPath("$.done").value(true));
    }

    @Test
    void deleteTodo() throws Exception {
        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Remove me\",\"done\":false}"))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/todos/1"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/todos/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void missingTodoReturnsNotFound() throws Exception {
        mockMvc.perform(get("/todos/999"))
                .andExpect(status().isNotFound());

        mockMvc.perform(put("/todos/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Missing\",\"done\":false}"))
                .andExpect(status().isNotFound());

        mockMvc.perform(delete("/todos/999"))
                .andExpect(status().isNotFound());
    }
}
