
package com.deepcode.linkedinautomation.repository;

import com.deepcode.linkedinautomation.entity.LinkedInPost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LinkedInPostRepository
        extends JpaRepository<LinkedInPost, Long> {

}
