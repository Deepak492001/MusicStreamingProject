package com.example.service.impl;

import com.example.entity.PlaybackSession;
import com.example.entity.Song;
import com.example.entity.User;
import com.example.enums.PlaybackStatus;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.PlaybackSessionRepository;
import com.example.repository.SongRepository;
import com.example.service.PlaybackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PlaybackServiceImpl implements PlaybackService {
    private final PlaybackSessionRepository playbackSessionRepository;
    private final SongRepository songRepository;


    public PlaybackSession playSong(Long songId, User user) {
        Song song = songRepository
                .findById(songId)
                .orElseThrow(() -> new ResourceNotFoundException("Song not found"));

        // Stop any currently playing song
        Optional<PlaybackSession> currentSession = playbackSessionRepository.findByUserAndStatus(user, PlaybackStatus.PLAYING);

        currentSession.ifPresent(session -> {
            session.setStatus(PlaybackStatus.STOPPED);
            playbackSessionRepository.save(session);
        });

        // Create new playback session
        PlaybackSession playbackSession = new PlaybackSession();
        playbackSession.setUser(user);
        playbackSession.setCurrentSong(song);
        playbackSession.setStatus(PlaybackStatus.PLAYING);

        return playbackSessionRepository.save(playbackSession);
    }

    public PlaybackSession pauseSong(User user) {
        PlaybackSession playbackSession = playbackSessionRepository
                .findByUserAndStatus(user, PlaybackStatus.PLAYING)
                .orElseThrow(() -> new RuntimeException("No song is currently playing"));

        playbackSession.setStatus(PlaybackStatus.PAUSED);
        // Calculate pausedAt based on start time and current time
        long secondsPlayed = java.time.Duration
                .between(playbackSession.getStartTime(), LocalDateTime.now())
                .getSeconds();
        playbackSession.setPausedAt((int) secondsPlayed);

        return playbackSessionRepository.save(playbackSession);
    }

    public PlaybackSession resumeSong(User user) {
        PlaybackSession playbackSession = playbackSessionRepository
                .findByUserAndStatus(user, PlaybackStatus.PAUSED)
                .orElseThrow(() -> new RuntimeException("No song is currently paused"));

        playbackSession.setStatus(PlaybackStatus.PLAYING);
        playbackSession.setStartTime(LocalDateTime
                .now()
                .minusSeconds(playbackSession.getPausedAt()));
        playbackSession.setPausedAt(null);

        return playbackSessionRepository.save(playbackSession);
    }

    public void stopSong(User user) {
        PlaybackSession playbackSession = playbackSessionRepository
                .findByUserAndStatus(user, PlaybackStatus.PLAYING)
                .orElseThrow(() -> new RuntimeException("No song is currently playing"));

        playbackSession.setStatus(PlaybackStatus.STOPPED);
        playbackSessionRepository.save(playbackSession);
    }

    public PlaybackSession getCurrentPlayback(User user) {
        return playbackSessionRepository
                .findByUserAndStatus(user, PlaybackStatus.PLAYING)
                .orElse(null);
    }

}

