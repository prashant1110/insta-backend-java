package com.prashant.Insta.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public  class FeedResponse {
    private Long postId;
    private String username;
    private String profileImageUrl;
    private String imageUrl;
    private String caption;
    private LocalDateTime createdAt;
}
