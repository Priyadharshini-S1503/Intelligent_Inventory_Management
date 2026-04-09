package com.inventra.inventra.controller;
import com.inventra.inventra.dto.*;
import com.inventra.inventra.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/auth")
@RequiredArgsConstructor @CrossOrigin(origins="*")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup") public ResponseEntity<ApiResponse<String>> signup(@RequestBody SignupRequest req) { return ResponseEntity.ok(authService.registerUser(req)); }
    @PostMapping("/login") public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest req) { return ResponseEntity.ok(authService.login(req)); }
    @PostMapping("/forgot-password") public ResponseEntity<ApiResponse<String>> forgot(@RequestBody Map<String,String> body) { return ResponseEntity.ok(authService.forgotPassword(body.get("email"))); }
    @PostMapping("/reset-password") public ResponseEntity<ApiResponse<String>> reset(@RequestBody Map<String,String> body) { return ResponseEntity.ok(authService.resetPassword(body.get("token"), body.get("newPassword"))); }
    @PostMapping("/change-password") public ResponseEntity<ApiResponse<String>> changePwd(@RequestBody Map<String,String> body, Authentication auth) { return ResponseEntity.ok(authService.changePassword(auth.getName(), body.get("currentPassword"), body.get("newPassword"))); }
}