package com.example.secure_notes_app.service;

import com.example.secure_notes_app.dto.AuthRequest;
import com.example.secure_notes_app.dto.AuthResponse;

public interface AuthService {

    AuthResponse register(AuthRequest request);

    AuthResponse login(AuthRequest request);
}
