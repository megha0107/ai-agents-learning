/** Generated with AGENTS.md rules – Megha's AI learning repo */
package com.megha.notes.controller;

import com.megha.notes.service.NoteService;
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

class NoteControllerTest {
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new NoteController(new NoteService()))
                .build();
    }

    @Test
    void createNote_whenTextProvided_returnsCreatedNote() throws Exception {
        mockMvc.perform(post("/notes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"Learn Spring Boot\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.text").value("Learn Spring Boot"))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void getNote_whenIdExists_returnsNote() throws Exception {
        mockMvc.perform(post("/notes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"First note\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/notes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text").value("First note"))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void getNotes_whenNotesExist_returnsNoteList() throws Exception {
        mockMvc.perform(post("/notes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"First\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/notes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].text").value("First"));
    }

    @Test
    void updateNote_whenIdExists_returnsUpdatedNote() throws Exception {
        mockMvc.perform(post("/notes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"Old text\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(put("/notes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"New text\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.text").value("New text"))
                .andExpect(jsonPath("$.createdAt").exists());
    }

    @Test
    void deleteNote_whenIdExists_returnsNoContent() throws Exception {
        mockMvc.perform(post("/notes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"Remove me\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/notes/1"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/notes/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void missingNote_whenRequested_returnsNotFound() throws Exception {
        mockMvc.perform(get("/notes/999"))
                .andExpect(status().isNotFound());

        mockMvc.perform(put("/notes/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"text\":\"Missing\"}"))
                .andExpect(status().isNotFound());

        mockMvc.perform(delete("/notes/999"))
                .andExpect(status().isNotFound());
    }
}
