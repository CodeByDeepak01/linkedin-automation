
package com.deepcode.linkedinautomation.controller;

import com.deepcode.linkedinautomation.dto.ApiResponse;
import com.deepcode.linkedinautomation.dto.LinkedInPostRequest;
import com.deepcode.linkedinautomation.dto.LinkedInPostResponse;
import com.deepcode.linkedinautomation.entity.LinkedInPost;
import com.deepcode.linkedinautomation.mapper.LinkedInPostMapper;
import com.deepcode.linkedinautomation.service.PostSearchService;
import jakarta.validation.Valid;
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
    public ApiResponse<LinkedInPostResponse> savePost(
            @Valid @RequestBody LinkedInPostRequest request) {

        LinkedInPost post = LinkedInPostMapper.toEntity(request);

        LinkedInPost savedPost = postSearchService.savePost(post);

        LinkedInPostResponse response =
                LinkedInPostMapper.toResponse(savedPost);

        return ApiResponse.success(
                "Post created successfully",
                response
        );
    }

    @GetMapping
    public ApiResponse<List<LinkedInPostResponse>> getAllPosts() {

        List<LinkedInPostResponse> posts =
                postSearchService.getAllPosts()
                        .stream()
                        .map(LinkedInPostMapper::toResponse)
                        .toList();

        return ApiResponse.success(
                "Posts fetched successfully",
                posts
        );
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
