package com.prashant.Insta.service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.prashant.Insta.entity.Post;
import com.prashant.Insta.entity.User;
import com.prashant.Insta.repository.PostRepo;
import com.prashant.Insta.repository.UserRepo;

@Service
public class PostService {

    @Autowired
    UserRepo userRepo;

    @Autowired
    PostRepo postRepo;

    @Autowired
    CloudinaryService cloudinaryService;
    

    public String createPost(String username, String caption, MultipartFile file) throws IOException {

        User user = userRepo.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

        String imageUrl = cloudinaryService.uploadImage(file);

        Post post = new Post();
        post.setCaption(caption);
        post.setImageUrl(imageUrl);
        post.setUser(user);
        postRepo.save(post);

        return "Post created successfully";

    }
}