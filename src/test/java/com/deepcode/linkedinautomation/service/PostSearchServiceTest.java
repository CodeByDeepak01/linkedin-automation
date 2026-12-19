package com.deepcode.linkedinautomation.service;

import com.deepcode.linkedinautomation.entity.LinkedInPost;
import com.deepcode.linkedinautomation.repository.LinkedInPostRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PostSearchServiceTest {

    @Mock
    private LinkedInPostRepository postRepository;

    @InjectMocks
    private PostSearchService postSearchService;

    @Test
    void getAllPostsShouldReturnAllPosts() {

        LinkedInPost post = new LinkedInPost();
        post.setContent("Java Developer C2C opportunity");

        when(postRepository.findAll())
                .thenReturn(List.of(post));

        List<LinkedInPost> result =
                postSearchService.getAllPosts();

        assertEquals(1, result.size());
        verify(postRepository).findAll();
    }

    @Test
    void searchRelevantPostsShouldReturnMatchingPosts() {

        LinkedInPost post1 = new LinkedInPost();
        post1.setContent("Java Developer C2C opportunity");

        LinkedInPost post2 = new LinkedInPost();
        post2.setContent("Software testing opportunity");

        when(postRepository.findAll())
                .thenReturn(List.of(post1, post2));

        List<LinkedInPost> result =
                postSearchService.searchRelevantPosts();

        assertEquals(1, result.size());
        assertTrue(
                result.get(0).getContent()
                        .contains("Java Developer C2C")
        );
    }
}