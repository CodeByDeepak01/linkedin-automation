
package com.deepcode.linkedinautomation.service;

import com.deepcode.linkedinautomation.entity.EmailDraft;
import com.deepcode.linkedinautomation.entity.EmailHistory;
import com.deepcode.linkedinautomation.entity.Recruiter;
import com.deepcode.linkedinautomation.repository.EmailDraftRepository;
import com.deepcode.linkedinautomation.repository.EmailHistoryRepository;
import com.deepcode.linkedinautomation.repository.RecruiterRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmailDraftService {

    private final RecruiterRepository recruiterRepository;
    private final EmailDraftRepository emailDraftRepository;
    private final EmailService emailService;
    private final EmailHistoryRepository emailHistoryRepository;

    public EmailDraftService(
            RecruiterRepository recruiterRepository,
            EmailDraftRepository emailDraftRepository,
            EmailService emailService,
            EmailHistoryRepository emailHistoryRepository) {

        this.recruiterRepository = recruiterRepository;
        this.emailDraftRepository = emailDraftRepository;
        this.emailService = emailService;
        this.emailHistoryRepository = emailHistoryRepository;
    }

    public EmailDraft createDraft(Long recruiterId) {

        Recruiter recruiter = recruiterRepository.findById(recruiterId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Recruiter not found"
                ));

        String subject = "Application Inquiry - Java Developer Opportunity";

        String body = "Hello " +
                (recruiter.getRecruiterName() != null
                        ? recruiter.getRecruiterName()
                        : "Recruiter") +
                ",\n\n" +
                "I hope you are doing well.\n\n" +
                "I am reaching out regarding the opportunity shared by " +
                (recruiter.getCompanyName() != null
                        ? recruiter.getCompanyName()
                        : "your company") +
                ". I am interested in learning more about the Java Developer opportunity.\n\n" +
                "Please let me know if there are any relevant openings.\n\n" +
                "Thank you for your time.\n\n" +
                "Best regards,\n" +
                "Deepak";

        EmailDraft draft = EmailDraft.builder()
                .recipientEmail(recruiter.getEmail())
                .subject(subject)
                .body(body)
                .status("PENDING")
                .createdAt(LocalDateTime.now())
                .build();

        return emailDraftRepository.save(draft);
    }


    public EmailDraft approveDraft(Long draftId) {

        EmailDraft draft = emailDraftRepository.findById(draftId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Email draft not found"
                ));

        if (!"PENDING".equals(draft.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only pending drafts can be approved"
            );
        }

        draft.setStatus("APPROVED");

        return emailDraftRepository.save(draft);
    }




    public EmailDraft sendApprovedDraft(Long draftId) {

        EmailDraft draft = emailDraftRepository.findById(draftId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Email draft not found"
                ));

        if (!"APPROVED".equals(draft.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only approved drafts can be sent"
            );
        }

        String status;
        String errorMessage = null;

        try {

            boolean testMode = emailService.sendDraft(draft);

            status = testMode ? "TEST_SENT" : "SENT";

            draft.setStatus(status);

            emailDraftRepository.save(draft);

        } catch (Exception e) {

            status = "FAILED";
            errorMessage = e.getMessage();

        }

        EmailHistory history = EmailHistory.builder()
                .draftId(draft.getId())
                .recipientEmail(draft.getRecipientEmail())
                .subject(draft.getSubject())
                .status(status)
                .errorMessage(errorMessage)
                .attemptedAt(LocalDateTime.now())
                .build();

        emailHistoryRepository.save(history);

        if ("FAILED".equals(status)) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Email sending failed. Check email history."
            );
        }

        return draft;
    }




    public EmailDraft markAsSent(Long draftId) {

        EmailDraft draft = emailDraftRepository.findById(draftId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Email draft not found"
                ));

        if (!"APPROVED".equals(draft.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only approved drafts can be sent"
            );
        }

        draft.setStatus("SENT");

        return emailDraftRepository.save(draft);
    }



    public List<EmailDraft> getAllDrafts() {
        return emailDraftRepository.findAll();
    }
}
