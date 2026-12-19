
package com.deepcode.linkedinautomation.repository;

import com.deepcode.linkedinautomation.entity.EmailDraft;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface EmailDraftRepository
        extends JpaRepository<EmailDraft, Long> {

    @Modifying
    @Transactional
    @Query("""
       UPDATE EmailDraft e
       SET e.status = 'SENDING'
       WHERE e.id = :draftId
       AND e.status = 'APPROVED'
       """)
    int claimApprovedDraft(@Param("draftId") Long draftId);
}