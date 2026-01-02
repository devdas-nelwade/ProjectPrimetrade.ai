package com.example.secure_notes_app.repository;

import com.example.secure_notes_app.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByUserId(Long userId);
    List<Note> findByUser_Email(String email);
}
