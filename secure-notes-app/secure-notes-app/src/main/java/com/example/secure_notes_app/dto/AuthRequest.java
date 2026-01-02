package com.example.secure_notes_app.dto;


import lombok.Data;

@Data
public class AuthRequest {

    private String email;
    private String password;
}
