package com.example.service;

import com.example.entity.PlaybackSession;
import com.example.entity.User;

public interface PlaybackService {
    PlaybackSession playSong(Long songId, User user);
    PlaybackSession pauseSong(User user);
    PlaybackSession resumeSong(User user);
    void stopSong(User user);
    PlaybackSession getCurrentPlayback(User user);
}
