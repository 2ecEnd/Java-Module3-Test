package com.example.advjavaaltcheckpoint_3.entities;

import com.example.advjavaaltcheckpoint_3.converters.EmployeeDtoAttributeConverter;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "outbox")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Outbox {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "payload_type", nullable = false)
    private String payloadType;

    @Column(nullable = false, columnDefinition = "jsonb")
    private String payload;
}