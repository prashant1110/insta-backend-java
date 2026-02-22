package com.prashant.Insta.controller;

import com.prashant.Insta.entity.User;
import com.prashant.Insta.service.FollowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class FollowController {

    @Autowired
    FollowService followService;

    @PostMapping("/{id}/follow")
    public String follow(@PathVariable Long id, Authentication authentication){
        return followService.followUser(id,authentication.getName());
    }

    @GetMapping("/{id}/followers")
    public List<User> followers(@PathVariable Long id) {
        return followService.getFollowers(id);
    }


    @GetMapping("/{id}/following")
    public List<User> following(@PathVariable Long id) {
        return followService.getFollowings(id);
    }


    @PostMapping("/{id}/unfollow")
    public String unfollow(
            @PathVariable Long id,
            Authentication authentication) {

        followService.unfollowUser(id, authentication.getName());
        return "Unfollowed successfully";
    }

    @GetMapping("/follow-requests")
    public List<User> pendingRequests(Authentication authentication) {
        return followService.getPendingRequests(authentication.getName());
    }

    @PostMapping("follow-request/{followId}/accept")
    public String acceptFollowRequest(@PathVariable Long followId,Authentication authentication){

        try {
            followService.acceptFollowRequest(followId,authentication.getName());
            return "Follow request accepted";
        } catch (Exception e) {
            return e.getMessage();
        }

    }

    @PostMapping("follow-request/{followId}/delete")
    public String rejectFollowRequest(@PathVariable Long followId,Authentication authentication){

        try {
            followService.rejectFollowRequest(followId,authentication.getName());
            return "Follow request deleted";
        } catch (Exception e) {
            return e.getMessage();
        }

    }

}
