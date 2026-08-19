package com.firsttry.template_service.service;


import com.firsttry.template_service.repository.TemplateRepository;
import org.springframework.stereotype.Service;
import com.firsttry.template_service.entity.Template;
import com.firsttry.template_service.service.TemplateService;


import java.util.UUID;
import java.time.Instant;
import java.util.List;

@Service
public class TemplateService {
    private final TemplateRepository templateRepository;
    public TemplateService(TemplateRepository templateRepository){
        this.templateRepository = templateRepository;
    }

    public Template create(Template template){
        template.setId(UUID.randomUUID());
        template.setStatus("ACTIVE");
        template.setCreatedAt(Instant.now());
        template.setUpdatedAt(Instant.now());
        return templateRepository.save(template);
    }

    public Template update(String code, Template template){
    Template existing = templateRepository.findByCode(code).orElseThrow(() -> new RuntimeException("Шаблон с кодом:" + code + "не найден"));
    existing.setName(template.getName());
    existing.setDescription(template.getDescription());
    existing.setType(template.getType());
    existing.setStatus(template.getStatus());
    existing.setUpdatedAt(Instant.now());
    return templateRepository.save(existing);
    }

    public List<Template> findAll(){
        return templateRepository.findAll();
    }

    public Template delete(String code){
        Template existing =  templateRepository.findByCode(code).orElseThrow(() -> new RuntimeException("Шаблон с кодом:" + code + "не найден"));
        existing.setStatus("ARCHIVED");
        return templateRepository.save(existing);
    }


    public Template findByCode(String code){
        return templateRepository.findByCode(code).orElseThrow(() -> new RuntimeException("Шаблон с кодом:" + code + "не найден"));
    }
}





