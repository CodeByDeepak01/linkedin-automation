
package com.deepcode.linkedinautomation.mapper;

import com.deepcode.linkedinautomation.dto.LinkedInPostRequest;
import com.deepcode.linkedinautomation.dto.LinkedInPostResponse;
import com.deepcode.linkedinautomation.entity.LinkedInPost;

public class LinkedInPostMapper {

    public static LinkedInPost toEntity(LinkedInPostRequest request) {
        return LinkedInPost.builder()
                .content(request.content())
                .location(request.location())
                .postUrl(request.postUrl())
                .postedAt(request.postedAt())
                .keyword(request.keyword())
                .build();
    }

    public static LinkedInPostResponse toResponse(LinkedInPost post) {
        return new LinkedInPostResponse(
                post.getId(),
                post.getContent(),
                post.getLocation(),
                post.getPostUrl(),
                post.getPostedAt(),
                post.getKeyword(),
                post.getProcessingStatus()
        );
    }
}
