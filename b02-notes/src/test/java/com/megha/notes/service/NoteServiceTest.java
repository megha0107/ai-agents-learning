/** Generated with AGENTS.md rules – Megha's AI learning repo */
package com.megha.notes.service;

import com.megha.notes.model.CreateNoteRequest;
import com.megha.notes.model.Note;
import com.megha.notes.model.UpdateNoteRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NoteServiceTest {
    // Tests written using java-unit-test-writer skill

    private NoteService noteService;

    @BeforeEach
    void setUp() {
        noteService = new NoteService();
    }

    @Test
    @DisplayName("Find all returns every created note")
    void findAll_whenNotesExist_returnsAllNotes() {
        Note first = noteService.create(new CreateNoteRequest("First"));
        Note second = noteService.create(new CreateNoteRequest("Second"));

        List<Note> result = noteService.findAll();

        assertEquals(2, result.size());
        assertTrue(result.contains(first));
        assertTrue(result.contains(second));
    }

    @Test
    @DisplayName("Find all returns an empty list when no notes exist")
    void findAll_whenNoNotesExist_returnsEmptyList() {
        assertTrue(noteService.findAll().isEmpty());
    }

    @Test
    @DisplayName("Find all returns a snapshot that does not change after deletion")
    void findAll_whenNoteIsDeletedLater_returnsOriginalSnapshot() {
        Note created = noteService.create(new CreateNoteRequest("Snapshot"));
        List<Note> snapshot = noteService.findAll();

        noteService.delete(created.id());

        assertEquals(1, snapshot.size());
        assertTrue(snapshot.contains(created));
        assertTrue(noteService.findAll().isEmpty());
    }

    @Test
    @DisplayName("Find by ID returns the note that exists")
    void findById_whenIdExists_returnsNote() {
        Note created = noteService.create(new CreateNoteRequest("Existing"));

        Optional<Note> result = noteService.findById(created.id());

        assertTrue(result.isPresent());
        assertEquals(created, result.orElseThrow());
    }

    @Test
    @DisplayName("Find by ID rejects a null ID")
    void findById_whenIdIsNull_throwsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> noteService.findById(null));
    }

    @Test
    @DisplayName("Find by ID returns empty when the note is missing")
    void findById_whenIdDoesNotExist_returnsEmptyOptional() {
        assertTrue(noteService.findById(999L).isEmpty());
    }

    @Test
    @DisplayName("Create stores a note and assigns an incremented ID")
    void create_whenTextProvided_returnsCreatedNote() {
        Note first = noteService.create(new CreateNoteRequest("First"));
        Note second = noteService.create(new CreateNoteRequest("Second"));

        assertEquals(1L, first.id());
        assertEquals("First", first.text());
        assertNotNull(first.createdAt());
        assertEquals(2L, second.id());
    }

    @Test
    @DisplayName("Create accepts an empty note text")
    void create_whenTextIsEmpty_returnsNoteWithEmptyText() {
        Note result = noteService.create(new CreateNoteRequest(""));

        assertEquals("", result.text());
        assertTrue(noteService.findById(result.id()).isPresent());
    }

    @Test
    @DisplayName("Create rejects a null request")
    void create_whenRequestIsNull_throwsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> noteService.create(null));
    }

    @Test
    @DisplayName("Update changes text and preserves the creation timestamp")
    void update_whenIdExists_returnsUpdatedNote() {
        Note created = noteService.create(new CreateNoteRequest("Old text"));

        Optional<Note> result = noteService.update(
                created.id(), new UpdateNoteRequest("New text"));

        assertTrue(result.isPresent());
        Note updated = result.orElseThrow();
        assertEquals(created.id(), updated.id());
        assertEquals("New text", updated.text());
        assertEquals(created.createdAt(), updated.createdAt());
    }

    @Test
    @DisplayName("Update rejects an empty ID")
    void update_whenIdIsZero_returnsEmptyOptional() {
        assertTrue(noteService.update(
                0L, new UpdateNoteRequest("Missing")).isEmpty());
    }

    @Test
    @DisplayName("Update returns empty when the note is missing")
    void update_whenIdDoesNotExist_returnsEmptyOptional() {
        assertTrue(noteService.update(
                999L, new UpdateNoteRequest("Missing")).isEmpty());
    }

    @Test
    @DisplayName("Delete removes an existing note")
    void delete_whenIdExists_removesNoteAndReturnsTrue() {
        Note created = noteService.create(new CreateNoteRequest("Remove"));

        boolean result = noteService.delete(created.id());

        assertTrue(result);
        assertTrue(noteService.findById(created.id()).isEmpty());
    }

    @Test
    @DisplayName("Delete rejects a zero ID")
    void delete_whenIdIsZero_returnsFalse() {
        assertFalse(noteService.delete(0L));
    }

    @Test
    @DisplayName("Delete rejects a missing note")
    void delete_whenIdDoesNotExist_returnsFalse() {
        assertFalse(noteService.delete(999L));
    }
}
