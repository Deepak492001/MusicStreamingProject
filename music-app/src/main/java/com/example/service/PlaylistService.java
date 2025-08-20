package com.example.service;

import com.example.entity.Playlist;
import com.example.entity.User;

import java.util.List;

public interface PlaylistService {
    Playlist createPlaylist(Playlist playlist, User createdBy);
    Playlist addSongToPlaylist(Long playlistId, Long songId, User user);
    Playlist removeSongFromPlaylist(Long playlistId, Long songId, User user);
    List<Playlist> getUserPlaylists(User user);
}
