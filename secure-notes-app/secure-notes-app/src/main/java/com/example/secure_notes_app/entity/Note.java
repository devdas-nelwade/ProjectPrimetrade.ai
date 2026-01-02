package com.example.secure_notes_app.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String content;
    private String userEmail;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
