
package com.deepcode.linkedinautomation.service;

import com.deepcode.linkedinautomation.entity.LinkedInPost;
import com.deepcode.linkedinautomation.entity.Recruiter;
import com.deepcode.linkedinautomation.repository.LinkedInPostRepository;
import com.deepcode.linkedinautomation.repository.RecruiterRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class RecruiterService {

    private final LinkedInPostRepository postRepository;
    private final RecruiterRepository recruiterRepository;

    public RecruiterService(
            LinkedInPostRepository postRepository,
            RecruiterRepository recruiterRepository) {

        this.postRepository = postRepository;
        this.recruiterRepository = recruiterRepository;
    }

    public Recruiter extractRecruiter(Long postId) {

        LinkedInPost post = postRepository.findById(postId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Post not found"
                ));

        String content = post.getContent();

        String name = extractField(content, "Recruiter");
        String company = extractField(content, "Company");
        String email = extractEmail(content);

        if (email == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No valid recruiter email found"
            );
        }

        Optional<Recruiter> existingRecruiter =
                recruiterRepository.findByEmailIgnoreCase(email);

        if (existingRecruiter.isPresent()) {
            return existingRecruiter.get();
        }

        Recruiter recruiter = Recruiter.builder()
                .recruiterName(name)
                .companyName(company)
                .email(email)
                .postUrl(post.getPostUrl())
                .extractedAt(LocalDateTime.now())
                .build();

        return recruiterRepository.save(recruiter);
    }

    private String extractField(String content, String field) {

        Pattern pattern = Pattern.compile(
                "(?im)^\\s*" + Pattern.quote(field)
                        + "\\s*:\\s*(.+?)\\s*$"
        );

        Matcher matcher = pattern.matcher(content);

        return matcher.find() ? matcher.group(1).trim() : null;
    }

    private String extractEmail(String content) {

        Pattern pattern = Pattern.compile(
                "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}"
        );

        Matcher matcher = pattern.matcher(content);

        return matcher.find()
                ? matcher.group().toLowerCase()
                : null;
    }

    public List<Recruiter> getAllRecruiters() {
        return recruiterRepository.findAll();
    }
}
