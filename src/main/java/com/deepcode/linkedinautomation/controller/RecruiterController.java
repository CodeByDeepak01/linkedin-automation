
package com.deepcode.linkedinautomation.controller;

import com.deepcode.linkedinautomation.dto.ApiResponse;
import com.deepcode.linkedinautomation.dto.RecruiterResponse;
import com.deepcode.linkedinautomation.entity.Recruiter;
import com.deepcode.linkedinautomation.service.RecruiterService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

    private final RecruiterService recruiterService;

    public RecruiterController(RecruiterService recruiterService) {
        this.recruiterService = recruiterService;
    }

    @PostMapping("/extract/{postId}")
    public ApiResponse<RecruiterResponse> extractRecruiter(
            @PathVariable Long postId) {

        Recruiter recruiter = recruiterService.extractRecruiter(postId);

        RecruiterResponse response = new RecruiterResponse(
                recruiter.getId(),
                recruiter.getRecruiterName(),
                recruiter.getCompanyName(),
                recruiter.getEmail(),
                recruiter.getPostUrl(),
                recruiter.getExtractedAt()
        );

        return ApiResponse.success(
                "Recruiter extracted successfully",
                response
        );
    }

    @GetMapping
    public ApiResponse<List<RecruiterResponse>> getAllRecruiters() {

        List<RecruiterResponse> recruiters = recruiterService
                .getAllRecruiters()
                .stream()
                .map(recruiter -> new RecruiterResponse(
                        recruiter.getId(),
                        recruiter.getRecruiterName(),
                        recruiter.getCompanyName(),
                        recruiter.getEmail(),
                        recruiter.getPostUrl(),
                        recruiter.getExtractedAt()
                ))
                .toList();

        return ApiResponse.success(
                "Recruiters fetched successfully",
                recruiters
        );
    }
}
