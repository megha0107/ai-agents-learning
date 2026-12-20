/** Generated with AGENTS.md rules – Megha's AI learning repo */
package com.megha.notes.service;

import com.megha.notes.model.CreateNoteRequest;
import com.megha.notes.model.Note;
import com.megha.notes.model.UpdateNoteRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class NoteService {
    private static final Logger log = LoggerFactory.getLogger(NoteService.class);

    private final ConcurrentMap<Long, Note> notes = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Note> findAll() {
        log.info("findAll");
        return new ArrayList<>(notes.values());
    }

    public Optional<Note> findById(Long id) {
        log.info("findById id={}", id);
        return Optional.ofNullable(notes.get(id));
    }

    public Note create(CreateNoteRequest request) {
        log.info("create text={}", request.text());
        long id = nextId.getAndIncrement();
        Note note = new Note(id, request.text(), Instant.now());
        notes.put(id, note);
        return note;
    }

    public Optional<Note> update(Long id, UpdateNoteRequest request) {
        log.info("update id={} text={}", id, request.text());
        if (!notes.containsKey(id)) {
            return Optional.empty();
        }

        Note existing = notes.get(id);
        Note updated = new Note(id, request.text(), existing.createdAt());
        notes.put(id, updated);
        return Optional.of(updated);
    }

    public boolean delete(Long id) {
        log.info("delete id={}", id);
        return notes.remove(id) != null;
    }
}
