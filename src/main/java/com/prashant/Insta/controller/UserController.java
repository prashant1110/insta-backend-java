package com.prashant.Insta.controller;

import com.prashant.Insta.dto.UpdateProfileRequest;
import com.prashant.Insta.dto.UserProfileResponse;
import com.prashant.Insta.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/get-user")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/{id}")
    public UserProfileResponse getUserProfile(@PathVariable Long id){
        return userService.getProfile(id);
    }

    @PostMapping("/me")
    public String updateProfile(@RequestBody UpdateProfileRequest request, Authentication authentication){
         userService.updateProfile(request,authentication.getName());

         return "Profile updated successfully";
    }

    @PostMapping("/me/profile-image")
    public String uploadProfileImage(
            @RequestParam("file") MultipartFile file,
            Authentication authentication) throws IOException {

        return userService.uploadProfileImage(authentication.getName(), file);
    }
}
