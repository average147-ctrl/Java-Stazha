package com.firsttry.template_service.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.Instant;
import java.util.UUID;
@Getter
@Setter

public class TemplateResponse {
    private UUID id;
    private String code;
    private String name;
    private String description;
    private String type;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;
}
