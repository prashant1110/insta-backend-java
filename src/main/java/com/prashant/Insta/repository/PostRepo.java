package com.prashant.Insta.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.prashant.Insta.entity.Post;

@Repository
public interface PostRepo extends JpaRepository<Post,Long> {

    @Query("""
            SELECT p FROM Post p WHERE p.user.id IN(
                SELECT f.following.id FROM Follow f WHERE f.follower.id = :userId AND f.status = 'ACCEPTED'
            )
            OR p.user.id = :userId
            """)
    Page<Post> getFeedPosts(Long userId, Pageable pageable);

}