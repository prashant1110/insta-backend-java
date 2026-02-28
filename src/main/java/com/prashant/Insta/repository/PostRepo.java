package com.prashant.Insta.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.prashant.Insta.entity.Post;

@Repository
public interface PostRepo extends JpaRepository<Post,Long> {

}