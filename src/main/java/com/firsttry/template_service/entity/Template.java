package com.firsttry.template_service.entity;

import lombok.Getter;
import lombok.Setter;


import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
@Getter
@Setter
@Entity
public class Template {
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;
    @Column(name = "name", nullable = false, length = 255)
    private String name;
    @Column(name = "code", nullable = false, unique = true, length = 255)
    private String code;
    @Column(name = "description")
    private String description;
    @Column(name = "type", nullable = false, length = 50)
    private String type;
    @Column(name = "status", nullable = false, length = 50)
    private String status;
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
