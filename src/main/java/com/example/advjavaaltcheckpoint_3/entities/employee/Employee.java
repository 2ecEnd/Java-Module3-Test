package com.example.advjavaaltcheckpoint_3.entities.employee;

import com.example.advjavaaltcheckpoint_3.enums.Gender;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Setter(AccessLevel.NONE)
    private UUID id;

    @Column(nullable = false)
    private Gender gender;

    @Embedded
    @NotNull
    private Name name;

    @Embedded
    @NotNull
    private Location location;

    @Column(nullable = false)
    private String email;

    @Embedded
    @NotNull
    private Login login;

    @Embedded
    @NotNull
    private DateOfBirth dateOfBirth;
}