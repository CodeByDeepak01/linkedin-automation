
package com.deepcode.linkedinautomation.controller;

import com.deepcode.linkedinautomation.service.EmailService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/test")
    public String sendTestEmail() {
        return emailService.sendTestEmail();
    }
}
