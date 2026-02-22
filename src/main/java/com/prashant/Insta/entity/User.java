package com.prashant.Insta.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String email;
    private String password;

    @Column(length = 150)
    private String bio;
    private boolean isPrivate;
    private String profileImageUrl;
    private LocalDateTime createdAt=LocalDateTime.now();
}
