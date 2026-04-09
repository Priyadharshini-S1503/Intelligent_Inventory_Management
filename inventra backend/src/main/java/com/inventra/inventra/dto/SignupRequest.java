package com.inventra.inventra.dto;
import lombok.Data;
@Data
public class SignupRequest {
    private String username, password, email, fullName, phoneNumber, role;
}