
package com.deepcode.linkedinautomation.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.deepcode.linkedinautomation.entity.EmailDraft;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    @Value("${app.mail.test-recipient}")
    private String testRecipient;

    @Value("${app.mail.test-mode:true}")
    private boolean testMode;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }


    public boolean sendDraft(EmailDraft draft) {

        SimpleMailMessage message = new SimpleMailMessage();

        String recipient = testMode
                ? testRecipient
                : draft.getRecipientEmail();

        message.setFrom(senderEmail);
        message.setTo(recipient);

        message.setSubject(
                (testMode ? "[TEST] " : "") + draft.getSubject()
        );

        message.setText(
                (testMode
                        ? "TEST MODE: This email was redirected to your test inbox.\n\n"
                        : "")
                        + draft.getBody()
        );

        mailSender.send(message);

        return testMode;
    }


    public String sendTestEmail() {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(senderEmail);
        message.setTo(testRecipient);
        message.setSubject("LinkedIn Automation - Test Email");

        message.setText(
                "Hello!\n\n" +
                        "This is a test email from my Spring Boot project.\n\n" +
                        "Email integration is working successfully!\n\n" +
                        "Regards,\n" +
                        "Deepak"
        );

        mailSender.send(message);

        return "Test email sent successfully to configured test recipient.";
    }
}
