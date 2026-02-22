package com.prashant.Insta.service;

import com.prashant.Insta.dto.UpdateProfileRequest;
import com.prashant.Insta.dto.UserProfileResponse;
import com.prashant.Insta.entity.User;
import com.prashant.Insta.repository.FollowRepo;
import com.prashant.Insta.repository.UserRepo;
import com.prashant.Insta.utils.Enum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    FollowRepo followRepo;

    @Autowired
    private CloudinaryService cloudinaryService;


    public UserProfileResponse getProfile(Long userId){

        User user=userRepo.findById(userId).orElseThrow(()->new UsernameNotFoundException("User doesnot exists"));

        int followersCount=followRepo.findByFollowingAndStatus(user, Enum.FollowStatus.ACCEPTED).size();

        int followingCount=followRepo.findByFollowerAndStatus(user, Enum.FollowStatus.ACCEPTED).size();

        return new UserProfileResponse(user.getId(),user.getUsername(),user.getBio(),user.getProfileImageUrl(),user.isPrivate(),followersCount,followingCount);

    }

    public void updateProfile(UpdateProfileRequest request,String username) {

        User user = userRepo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("user not found"));

        if (request.getBio() != null) {
            user.setBio(request.getBio());
        }

        if (request.getIsPrivate() != null) {
            user.setPrivate(request.getIsPrivate());
        }

        if (request.getProfileImageUrl() != null) {
            user.setProfileImageUrl(request.getProfileImageUrl());
        }

        userRepo.save(user);
    }



    public String uploadProfileImage(String username, MultipartFile file) throws IOException {

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String imageUrl = cloudinaryService.uploadImage(file);

        user.setProfileImageUrl(imageUrl);
        userRepo.save(user);

        return imageUrl;
    }

}
