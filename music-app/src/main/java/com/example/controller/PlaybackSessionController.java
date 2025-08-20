package com.example.controller;

import com.example.entity.PlaybackSession;
import com.example.entity.User;
import com.example.service.PlaybackService;
import com.example.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequiredArgsConstructor
public class PlaybackSessionController {

    private final PlaybackService playbackService;
    private final UserService userService;

    @PostMapping("/play/{songId}")
    public PlaybackSession playSong(@PathVariable Long songId, Principal principal) {
        User user = userService.getCurrentUser(principal);
        return playbackService.playSong(songId, user);
    }

    @PostMapping("/pause")
    public PlaybackSession pauseSong(Principal principal) {
        User user = userService.getCurrentUser(principal);
        return playbackService.pauseSong(user);
    }

    @PostMapping("/resume")
    public PlaybackSession resumeSong(Principal principal) {
        User user = userService.getCurrentUser(principal);
        return playbackService.resumeSong(user);
    }

    @PostMapping("/stop")
    public void stopSong(Principal principal) {
        User user = userService.getCurrentUser(principal);
        playbackService.stopSong(user);
    }

    @GetMapping("/current")
    public ResponseEntity<PlaybackSession> getCurrentPlayback(Principal principal) {
        User user = userService.getCurrentUser(principal);
        PlaybackSession playback = playbackService.getCurrentPlayback(user);

        if (playback == null) {
            return ResponseEntity
                    .noContent()
                    .build();
        }
        return ResponseEntity.ok(playback);
    }
}
