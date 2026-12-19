
package com.deepcode.linkedinautomation.service;

import com.deepcode.linkedinautomation.entity.LinkedInPost;
import com.deepcode.linkedinautomation.repository.LinkedInPostRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PostSearchService {

    private final Set<String> keywords = Set.of(
            "Java Developer C2C",
            "Bench",
            "Sales",
            "W2",
            "Full-Time",
            "Hotlist"
    );

    private final LinkedInPostRepository postRepository;

    public PostSearchService(LinkedInPostRepository postRepository) {
        this.postRepository = postRepository;
    }


    public List<LinkedInPost> searchRelevantPosts() {

        List<LinkedInPost> posts = postRepository.findAll();

        return posts.stream()
                .filter(post -> post.getContent() != null)
                .filter(post -> keywords.stream()
                        .anyMatch(keyword ->
                                post.getContent()
                                        .toLowerCase()
                                        .contains(keyword.toLowerCase())
                        )
                )
                .collect(Collectors.toList());
    }


    private boolean isWithinLast24Hours(LinkedInPost post) {

        if (post.getPostedAt() == null) {
            return false;
        }

        LocalDateTime now = LocalDateTime.now();

        LocalDateTime last24Hours = now.minusHours(24);

        return !post.getPostedAt().isBefore(last24Hours)
                && !post.getPostedAt().isAfter(now);
    }


    private boolean isUsLocation(LinkedInPost post) {

        if (post.getLocation() == null) {
            return false;
        }

        String location = post.getLocation().toLowerCase();

        return location.contains("usa")
                || location.contains("united states")
                || location.contains("us");
    }


    public List<LinkedInPost> getQualifiedPosts() {

        List<LinkedInPost> posts = postRepository.findAll();

        return posts.stream()
                .filter(post -> post.getContent() != null)
                .filter(post -> keywords.stream()
                        .anyMatch(keyword ->
                                post.getContent().toLowerCase()
                                        .contains(keyword.toLowerCase())
                        )
                )
                .filter(this::isWithinLast24Hours)
                .filter(this::isUsLocation)
                .collect(Collectors.toList());
    }


    public LinkedInPost savePost(LinkedInPost post) {

        if (post.getProcessingStatus() == null) {
            post.setProcessingStatus("PENDING");
        }

        post.setProcessingUpdatedAt(LocalDateTime.now());

        return postRepository.save(post);
    }

    public List<LinkedInPost> getAllPosts() {
        return postRepository.findAll();
    }
}
