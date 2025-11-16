package com.example.mini_hr_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "app_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Column(name ="username")
    private String username;

    @Getter
    @Column(name = "password")
    private String password; // BCrypt

    @Getter
    @Column(name = "role")
    private String role; // TEst: "ROLE_ADMIN"

}
