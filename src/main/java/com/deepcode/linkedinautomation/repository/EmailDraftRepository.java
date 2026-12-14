
package com.deepcode.linkedinautomation.repository;

import com.deepcode.linkedinautomation.entity.EmailDraft;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailDraftRepository
        extends JpaRepository<EmailDraft, Long> {
}