package com.firsttry.template_service.dto;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter

public class TemplateCreateRequest {
    private String code;
    private String name;
    private String description;
    private String type;
}
