package com.example.secure_notes_app.service;

import com.example.secure_notes_app.entity.Note;

import java.util.List;

public interface NoteService {

    Note create(Note note, String email);
    List<Note> getMyNotes(String email);
    Note update(Long id, Note note, String email);
    void delete(Long id, String email);
}
