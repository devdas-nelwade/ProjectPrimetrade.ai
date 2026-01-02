package com.example.secure_notes_app.controller;


import org.springframework.security.core.Authentication;

import com.example.secure_notes_app.entity.Note;
import com.example.secure_notes_app.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {
    @Autowired
    private NoteService noteService;

    @PostMapping
    public Note create(@RequestBody Note note, Authentication auth) {
        return noteService.create(note, auth.getName());
    }

    @GetMapping
    public List<Note> myNotes(Authentication auth) {
        return noteService.getMyNotes(auth.getName());
    }

    @PutMapping("/{id}")
    public Note update(@PathVariable Long id,
                       @RequestBody Note note,
                       Authentication auth) {
        return noteService.update(id, note, auth.getName());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, Authentication auth) {
        noteService.delete(id, auth.getName());
    }
}

