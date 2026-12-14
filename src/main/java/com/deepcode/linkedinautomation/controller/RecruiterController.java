
package com.deepcode.linkedinautomation.controller;

import com.deepcode.linkedinautomation.entity.Recruiter;
import com.deepcode.linkedinautomation.service.RecruiterService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

    private final RecruiterService recruiterService;

    public RecruiterController(RecruiterService recruiterService) {
        this.recruiterService = recruiterService;
    }

    @PostMapping("/extract/{postId}")
    public Recruiter extractRecruiter(@PathVariable Long postId) {
        return recruiterService.extractRecruiter(postId);
    }
}
