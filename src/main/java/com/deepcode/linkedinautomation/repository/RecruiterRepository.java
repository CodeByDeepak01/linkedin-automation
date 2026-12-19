
package com.deepcode.linkedinautomation.repository;

import com.deepcode.linkedinautomation.entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RecruiterRepository
        extends JpaRepository<Recruiter, Long> {

    boolean existsByEmail(String email);

    Optional<Recruiter> findByEmailIgnoreCase(String email);

}
