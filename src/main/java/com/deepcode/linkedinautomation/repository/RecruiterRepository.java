
package com.deepcode.linkedinautomation.repository;

import com.deepcode.linkedinautomation.entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecruiterRepository
        extends JpaRepository<Recruiter, Long> {

    boolean existsByEmail(String email);

}
