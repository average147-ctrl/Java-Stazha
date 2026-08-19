package com.firsttry.template_service.controller;

import com.firsttry.template_service.entity.Template;
import com.firsttry.template_service.repository.TemplateRepository;
import com.firsttry.template_service.service.TemplateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/api/templates")
public class TemplateController {
    private final TemplateService templateService;

    public TemplateController(TemplateService templateService) {
        this.templateService = templateService;
    }
      @GetMapping
      public List<Template> findAll() {
          return templateService.findAll();
      }

      @PostMapping
      public Template create(@RequestBody Template template) {
          return templateService.create(template);
      }

      @GetMapping("/{code}")
      public Template getByCode(@PathVariable String code)  {
          return templateService.findByCode(code);
      }

      @PatchMapping("/{code}")
      public Template update(@PathVariable String code, @RequestBody Template template) {
          return templateService.update(code, template);
      }
    
      @DeleteMapping("/{code}")
      public Template delete(@PathVariable String code) {
          return templateService.delete(code);
      }
}
