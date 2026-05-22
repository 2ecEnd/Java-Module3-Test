package com.example.advjavaaltcheckpoint_3.entities.employee;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Login {
    @Column(nullable = false)
    private UUID uuid;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String salt;

    @Column(nullable = false)
    private String md5;

    @Column(nullable = false)
    private String sha1;

    @Column(nullable = false)
    private String sha256;
}