package com.inventra.inventra.service;
import com.inventra.inventra.dto.*;
import com.inventra.inventra.model.*;
import com.inventra.inventra.repository.UserRepository;
import com.inventra.inventra.security.JWTUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service @RequiredArgsConstructor
public class AuthService implements UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTUtility jwtUtility;
    private final AuthenticationManager authenticationManager;
    private final EmailService emailService;

    public ApiResponse<String> registerUser(SignupRequest req) {
        if (userRepository.existsByUsername(req.getUsername())) return ApiResponse.error("Username already exists");
        if (userRepository.existsByEmail(req.getEmail())) return ApiResponse.error("Email already registered");
        Role role;
        try { role = Role.valueOf(req.getRole().toUpperCase()); } catch (Exception e) { role = Role.EMPLOYEE; }
        userRepository.save(User.builder()
                .username(req.getUsername()).password(passwordEncoder.encode(req.getPassword()))
                .email(req.getEmail()).fullName(req.getFullName())
                .phoneNumber(req.getPhoneNumber()).role(role).build());
        return ApiResponse.success("Registered successfully", null);
    }

    public ApiResponse<AuthResponse> login(LoginRequest req) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
        } catch (Exception e) { return ApiResponse.error("Invalid username or password"); }
        User user = userRepository.findByUsername(req.getUsername()).orElseThrow();
        String token = jwtUtility.generateToken(loadUserByUsername(req.getUsername()));
        return ApiResponse.success("Login successful", new AuthResponse(token, user.getUsername(), user.getRole().name(), "OK"));
    }

    public ApiResponse<String> forgotPassword(String email) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) return ApiResponse.error("Email not registered");
        String token = UUID.randomUUID().toString();
        user.setResetToken(token);
        user.setResetTokenExpiry(LocalDateTime.now().plusHours(1));
        userRepository.save(user);
        emailService.sendResetLink(email, token);
        return ApiResponse.success("Reset link sent to your email", null);
    }

    public ApiResponse<String> resetPassword(String token, String newPassword) {
        User user = userRepository.findByResetToken(token).orElse(null);
        if (user == null) return ApiResponse.error("Invalid token");
        if (user.getResetTokenExpiry().isBefore(LocalDateTime.now())) return ApiResponse.error("Token expired");
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setResetToken(null); user.setResetTokenExpiry(null);
        userRepository.save(user);
        return ApiResponse.success("Password reset successful", null);
    }

    public ApiResponse<String> changePassword(String username, String current, String newPwd) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return ApiResponse.error("User not found");
        if (!passwordEncoder.matches(current, user.getPassword())) return ApiResponse.error("Current password is incorrect");
        if (newPwd == null || newPwd.length() < 6) return ApiResponse.error("Password must be at least 6 characters");
        user.setPassword(passwordEncoder.encode(newPwd));
        userRepository.save(user);
        return ApiResponse.success("Password changed successfully", null);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(), user.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())));
    }
}