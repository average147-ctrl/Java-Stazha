package com.firsttry.template_service.repository;

import com.firsttry.template_service.entity.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface TemplateRepository extends JpaRepository<Template,UUID> {
    Optional<Template> findByCode(String code);
}
