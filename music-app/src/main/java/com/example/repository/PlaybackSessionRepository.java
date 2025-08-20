package com.example.repository;

import com.example.entity.PlaybackSession;
import com.example.entity.User;
import com.example.enums.PlaybackStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlaybackSessionRepository extends JpaRepository<PlaybackSession, Long> {
    Optional<PlaybackSession> findByUserAndStatus(User user, PlaybackStatus status);
    List<PlaybackSession> findByUser(User user);
}