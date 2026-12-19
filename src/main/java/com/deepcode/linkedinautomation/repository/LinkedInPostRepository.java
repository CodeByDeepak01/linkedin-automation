
package com.deepcode.linkedinautomation.repository;

import com.deepcode.linkedinautomation.entity.LinkedInPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

public interface LinkedInPostRepository
        extends JpaRepository<LinkedInPost, Long> {

    @Modifying
    @Transactional
    @Query("""
       UPDATE LinkedInPost p
       SET p.processingStatus = 'PENDING',
           p.processingUpdatedAt = CURRENT_TIMESTAMP
       WHERE p.processingStatus = 'PROCESSING'
       AND p.processingUpdatedAt < :cutoff
       """)
    int recoverStuckPosts(@Param("cutoff") LocalDateTime cutoff);
}
