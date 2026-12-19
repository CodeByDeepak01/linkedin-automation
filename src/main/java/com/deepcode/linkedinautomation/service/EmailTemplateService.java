package com.deepcode.linkedinautomation.service;

import com.deepcode.linkedinautomation.dto.EmailTemplateRequest;
import com.deepcode.linkedinautomation.dto.EmailTemplateResponse;
import com.deepcode.linkedinautomation.entity.EmailTemplate;
import com.deepcode.linkedinautomation.repository.EmailTemplateRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmailTemplateService {

    private final EmailTemplateRepository templateRepository;

    public EmailTemplateService(
            EmailTemplateRepository templateRepository) {
        this.templateRepository = templateRepository;
    }

    public EmailTemplateResponse createTemplate(
            EmailTemplateRequest request) {

        if (templateRepository.existsByNameIgnoreCase(request.name().trim())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Template name already exists"
            );
        }

        LocalDateTime now = LocalDateTime.now();

        EmailTemplate template = EmailTemplate.builder()
                .name(request.name().trim())
                .subject(request.subject())
                .body(request.body())
                .active(request.active())
                .createdAt(now)
                .updatedAt(now)
                .build();

        return toResponse(templateRepository.save(template));
    }

    public List<EmailTemplateResponse> getAllTemplates() {
        return templateRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public EmailTemplateResponse getTemplate(Long id) {

        EmailTemplate template = templateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Email template not found"
                ));

        return toResponse(template);
    }

    public EmailTemplateResponse updateTemplate(
            Long id, EmailTemplateRequest request) {

        EmailTemplate template = templateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Email template not found"
                ));

        templateRepository.findByNameIgnoreCase(request.name().trim())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Template name already exists"
                    );
                });

        template.setName(request.name().trim());
        template.setSubject(request.subject());
        template.setBody(request.body());
        template.setActive(request.active());
        template.setUpdatedAt(LocalDateTime.now());

        return toResponse(templateRepository.save(template));
    }

    private EmailTemplateResponse toResponse(EmailTemplate template) {

        return new EmailTemplateResponse(
                template.getId(),
                template.getName(),
                template.getSubject(),
                template.getBody(),
                template.isActive(),
                template.getCreatedAt(),
                template.getUpdatedAt()
        );
    }
}