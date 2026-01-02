package com.example.secure_notes_app.service.impl;


import com.example.secure_notes_app.entity.Note;
import com.example.secure_notes_app.entity.User;
import com.example.secure_notes_app.repository.NoteRepository;
import com.example.secure_notes_app.repository.UserRepository;
import com.example.secure_notes_app.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepo;
    private final UserRepository userRepo;

    @Override
    public Note create(Note note, String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        note.setUser(user); // ✅ CORRECT
        return noteRepo.save(note);
    }

    @Override
    public List<Note> getMyNotes(String email) {
        return noteRepo.findByUser_Email(email); // ✅ HERE
    }

    @Override
    public Note update(Long id, Note note, String email) {
        Note existing = noteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));

        if (!existing.getUser().getEmail().equals(email))
            throw new RuntimeException("Unauthorized");

        existing.setTitle(note.getTitle());
        existing.setContent(note.getContent());
        return noteRepo.save(existing);
    }

    @Override
    public void delete(Long id, String email) {
        Note note = noteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));

        if (!note.getUser().getEmail().equals(email))
            throw new RuntimeException("Unauthorized");

        noteRepo.delete(note);
    }


}
