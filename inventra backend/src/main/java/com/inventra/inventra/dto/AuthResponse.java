package com.inventra.inventra.dto;
import lombok.*;
@Data @AllArgsConstructor
public class AuthResponse { private String token, username, role, message; }