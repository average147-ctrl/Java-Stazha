package com.firsttry.template_service.dto;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter

public class TemplateUpdateRequest {
    private String name;
    private String description;
    private String type;
    private String status;

}
