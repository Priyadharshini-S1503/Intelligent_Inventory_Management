package com.inventra.inventra.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name="users")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(unique=true,nullable=false) private String username;
    @Column(nullable=false)             private String password;
    @Column(unique=true,nullable=false) private String email;
    @Column(name="full_name")           private String fullName;
    @Column(name="phone_number")        private String phoneNumber;
    @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role;
    @Builder.Default private Boolean active = true;
    @Column(name="reset_token")         private String resetToken;
    @Column(name="reset_token_expiry")  private LocalDateTime resetTokenExpiry;
    @Column(name="created_at") @Builder.Default private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt;
    @PreUpdate public void preUpdate() { this.updatedAt = LocalDateTime.now(); }
}