package com.prashant.Insta.service;

import com.prashant.Insta.entity.Follow;
import com.prashant.Insta.entity.User;
import com.prashant.Insta.repository.FollowRepo;
import com.prashant.Insta.repository.UserRepo;
import com.prashant.Insta.utils.Enum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FollowService {

    @Autowired
    UserRepo userRepo;

    @Autowired
    FollowRepo followRepo;

    public String followUser(Long targetUserId,String currUsername){

        //current user
        User follower=userRepo.findByUsername(currUsername).orElseThrow(()->new RuntimeException("User not found")); //logged user

        //targeted user
        User following=userRepo.findById(targetUserId).orElseThrow(()->new RuntimeException("Targeted User not found")); //friends

        if(follower.getId().equals(following.getId())){
            throw new RuntimeException("You cannot follow yourself");
        }

        if(followRepo.findByFollowerAndFollowing(follower,following).isPresent()){
            throw new RuntimeException("Already followed");
        }

        Follow follow=new Follow();
        follow.setFollower(follower);
        follow.setFollowing(following);

        if(following.isPrivate()){
            follow.setStatus(Enum.FollowStatus.PENDING);
        }else {
            follow.setStatus(Enum.FollowStatus.ACCEPTED);
        }

        followRepo.save(follow);
        return follow.getStatus() == Enum.FollowStatus.PENDING ?"Follow request sent" :"Now Following user";

    }

    public List<User> getFollowers(Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return followRepo.findByFollowingAndStatus(user, Enum.FollowStatus.ACCEPTED)
                .stream()
                .map(Follow::getFollower)
                .toList();
    }

    public List<User> getFollowings(Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return followRepo.findByFollowerAndStatus(user, Enum.FollowStatus.ACCEPTED)
                .stream()
                .map(Follow::getFollower)
                .toList();
    }

    public void unfollowUser(Long targetUserId, String currentUsername) {

        User follower = userRepo.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("User not found"));

        User following = userRepo.findById(targetUserId)
                .orElseThrow(() -> new RuntimeException("Target user not found"));

        Follow follow = followRepo
                .findByFollowerAndFollowing(follower, following)
                .orElseThrow(() -> new RuntimeException("Not following"));

        followRepo.delete(follow);
    }

    public List<User> getPendingRequests(String userName){
        User user=userRepo.findByUsername(userName).orElseThrow(()-> new UsernameNotFoundException("User not found"));

        return followRepo.findByFollowingAndStatus(user,Enum.FollowStatus.PENDING).stream().map(Follow::getFollower).toList();
    }

    public void acceptFollowRequest(Long followId,String currentUserName){
        User currentUser=userRepo.findByUsername(currentUserName).orElseThrow(()-> new UsernameNotFoundException("User doesnot exists"));
        Follow follow=followRepo.findByIdAndFollowing(followId,currentUser).orElseThrow(()->new RuntimeException("Follow requeest is not there"));

        if(follow.getStatus() != Enum.FollowStatus.PENDING){
            throw new RuntimeException("Follow request already proceesed");
        }

        follow.setStatus(Enum.FollowStatus.ACCEPTED);
        followRepo.save(follow);
    }

    public void rejectFollowRequest(Long followId, String currentUsername) {

        User currentUser = userRepo.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Follow follow = followRepo
                .findByIdAndFollowing(followId, currentUser)
                .orElseThrow(() -> new RuntimeException("Follow request not found"));

        if (follow.getStatus() != Enum.FollowStatus.PENDING) {
            throw new RuntimeException("Follow request already processed");
        }

        followRepo.delete(follow);
    }
}
