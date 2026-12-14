
package com.deepcode.linkedinautomation.controller;

import com.deepcode.linkedinautomation.entity.LinkedInPost;
import com.deepcode.linkedinautomation.service.PostSearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostSearchService postSearchService;

    public PostController(PostSearchService postSearchService) {
        this.postSearchService = postSearchService;
    }

    @PostMapping
    public LinkedInPost savePost(@RequestBody LinkedInPost post) {
        return postSearchService.savePost(post);
    }

    @GetMapping
    public List<LinkedInPost> getAllPosts() {
        return postSearchService.getAllPosts();
    }

    @GetMapping("/relevant")
    public List<LinkedInPost> getRelevantPosts() {
        return postSearchService.searchRelevantPosts();
    }

    @GetMapping("/qualified")
    public List<LinkedInPost> getQualifiedPosts() {
        return postSearchService.getQualifiedPosts();
    }
}
