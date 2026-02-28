package com.prashant.Insta.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.prashant.Insta.dto.FeedResponse;
import com.prashant.Insta.service.PostService;

@RestController
@RequestMapping("/posts")
public class PostController {

    @Autowired
    PostService postService;
    

    @PostMapping("/create")
    public String createPost(@RequestParam("caption") String caption, @RequestParam("file") MultipartFile file,Authentication authentication) throws IOException {
        return postService.createPost(authentication.getName(), caption, file);
    }

    @GetMapping("/feed")
    public Page<FeedResponse> getFeedPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Authentication authentication) {
        System.out.println(authentication.getName());
        System.out.println(page);
        System.out.println(size);
        return postService.getFeedPosts(authentication.getName(), page, size);
    }
}
