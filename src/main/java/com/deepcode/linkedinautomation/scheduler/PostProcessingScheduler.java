package com.deepcode.linkedinautomation.scheduler;

import com.deepcode.linkedinautomation.entity.LinkedInPost;
import com.deepcode.linkedinautomation.entity.Recruiter;
import com.deepcode.linkedinautomation.repository.LinkedInPostRepository;
import com.deepcode.linkedinautomation.service.EmailDraftService;
import com.deepcode.linkedinautomation.service.PostSearchService;
import com.deepcode.linkedinautomation.service.RecruiterService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Slf4j
public class PostProcessingScheduler {

    private final PostSearchService postSearchService;
    private final RecruiterService recruiterService;
    private final EmailDraftService emailDraftService;
    private final LinkedInPostRepository postRepository;

    @Value("${app.email.default-template-id:1}")
    private Long templateId;

    public PostProcessingScheduler(
            PostSearchService postSearchService,
            RecruiterService recruiterService,
            EmailDraftService emailDraftService,
            LinkedInPostRepository postRepository) {

        this.postSearchService = postSearchService;
        this.recruiterService = recruiterService;
        this.emailDraftService = emailDraftService;
        this.postRepository = postRepository;
    }

    @Scheduled(
            fixedDelayString = "${app.processing.delay:300000}",
            initialDelay = 10000
    )
    public void processPosts() {

        List<LinkedInPost> posts =
                postSearchService.getQualifiedPosts();

        for (LinkedInPost post : posts) {

            if (!"PENDING".equals(post.getProcessingStatus())) {
                continue;
            }

            try {
                post.setProcessingStatus("PROCESSING");
                postRepository.save(post);

                Recruiter recruiter =
                        recruiterService.extractRecruiter(post.getId());

                emailDraftService.createDraft(
                        recruiter.getId(),
                        templateId
                );

                post.setProcessingStatus("PROCESSED");
                postRepository.save(post);

                log.info("Post {} processed successfully", post.getId());

            } catch (Exception e) {

                post.setProcessingStatus("FAILED");
                postRepository.save(post);

                log.error(
                        "Post {} processing failed: {}",
                        post.getId(),
                        e.getMessage()
                );
            }
        }
    }

    @Scheduled(fixedDelay = 300000)
    public void recoverStuckPosts() {

        LocalDateTime cutoff = LocalDateTime.now().minusMinutes(10);

        int recovered = postRepository.recoverStuckPosts(cutoff);

        if (recovered > 0) {
            log.info("{} stuck posts recovered", recovered);
        }
    }
}