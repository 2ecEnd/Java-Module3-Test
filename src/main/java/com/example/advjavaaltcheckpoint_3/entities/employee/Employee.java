package com.example.advjavaaltcheckpoint_3.entities.employee;

import com.example.advjavaaltcheckpoint_3.enums.Gender;
import jakarta.persistence.*;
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

    private Gender gender;

    @Embedded
    private Name name;

    @Embedded
    private Location location;

    private String email;

    @Embedded
    private Login login;

    @Embedded
    private DateOfBirth dateOfBirth;
}