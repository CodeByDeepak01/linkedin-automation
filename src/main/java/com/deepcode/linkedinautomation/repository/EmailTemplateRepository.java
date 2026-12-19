package com.deepcode.linkedinautomation.repository;

import com.deepcode.linkedinautomation.entity.EmailTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmailTemplateRepository
        extends JpaRepository<EmailTemplate, Long> {

    Optional<EmailTemplate> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    List<EmailTemplate> findByActiveTrue();
}
