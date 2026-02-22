package com.prashant.Insta.entity;

import com.prashant.Insta.utils.Enum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "follows",
        uniqueConstraints = {
        @UniqueConstraint(columnNames = {"follower_id","following_id"})
})
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Follow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "follower_id")
    private User follower;

    @ManyToOne
    @JoinColumn(name = "following_id")
    private User following;

    @Enumerated(EnumType.STRING)
    private Enum.FollowStatus status;

    private LocalDateTime createdAt = LocalDateTime.now();
}
