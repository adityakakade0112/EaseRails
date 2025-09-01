package com.easerailsapplication.backend.model;

import java.time.LocalDateTime;
import lombok.*; //here we don't need to import each annotation separately for getter,setter etc

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity
@Table(name = "users")
public class User {
        @Id

        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @NotBlank(message = "Username cannot be empty")
        @Column(unique = true, nullable = false, length = 20)
        private String username;
        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Email should be valid")
        @Column(unique = true, nullable = false)
        private String email;
        @NotBlank(message = "Password cannot be empty")
        @Size(min = 6, max = 20, message = "Password must be at least 6 characters long")
        @Column(nullable = false)
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
        private String password;
        @Column(updatable = false)
        private LocalDateTime createdAt;

}
