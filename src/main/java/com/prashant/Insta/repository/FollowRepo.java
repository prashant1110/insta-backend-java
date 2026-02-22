package com.prashant.Insta.repository;

import com.prashant.Insta.entity.Follow;
import com.prashant.Insta.entity.User;
import com.prashant.Insta.utils.Enum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FollowRepo extends JpaRepository<Follow,Long> {

    Optional<Follow> findByFollowerAndFollowing(User follower,User following);

    List<Follow> findByFollowerAndStatus(User follower, Enum.FollowStatus status);

    List<Follow> findByFollowingAndStatus(User following, Enum.FollowStatus status);

    Optional<Follow> findByIdAndFollowing(Long id, User following);
}
