package com.example.entity;

import com.example.enums.PlaybackStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "playback_sessions")
public class PlaybackSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;


    private Integer pausedAt; // in seconds
    private LocalDateTime startTime;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_song_id")
    private Song currentSong;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private PlaybackStatus status = PlaybackStatus.STOPPED;

    @Column(name = "current_position_seconds")
    private Integer currentPositionSeconds = 0;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public PlaybackSession() {
        this.updatedAt = LocalDateTime.now();
    }

    public PlaybackSession(User user) {
        this();
        this.user = user;
    }


}