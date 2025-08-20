package com.example.service.impl;

import com.example.entity.Playlist;
import com.example.entity.Song;
import com.example.entity.User;
import com.example.exception.ResourceNotFoundException;
import com.example.exception.UnauthorizedException;
import com.example.repository.PlaylistRepository;
import com.example.repository.SongRepository;
import com.example.repository.UserRepository;
import com.example.service.PlaylistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class PlaylistServiceImpl implements PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final SongRepository songRepository;

    @Override
    public Playlist createPlaylist(Playlist playlist, User createdBy) {
        playlist.setCreatedBy(createdBy);
        return playlistRepository.save(playlist);
    }

    @Override
    public List<Playlist> getUserPlaylists(User user) {
        return playlistRepository.findByCreatedBy(user);
    }

    @Override
    public Playlist addSongToPlaylist(Long playlistId, Long songId, User user) {
        Playlist playlist = playlistRepository.findById(playlistId)
                                              .orElseThrow(() -> new ResourceNotFoundException("Playlist not found"));

        if (!playlist.getCreatedBy().getId().equals(user.getId())) {
            throw new UnauthorizedException("You don't have permission to modify this playlist");
        }

        Song song = songRepository.findById(songId)
                                  .orElseThrow(() -> new ResourceNotFoundException("Song not found with id " + songId));

        playlist.getSongs().add(song);
        return playlistRepository.save(playlist);
    }

    @Override
    public Playlist removeSongFromPlaylist(Long playlistId, Long songId, User user) {
        Playlist playlist = playlistRepository.findById(playlistId)
                                              .orElseThrow(() -> new ResourceNotFoundException("Playlist not found"));

        if (!playlist.getCreatedBy().getId().equals(user.getId())) {
            throw new UnauthorizedException("You don't have permission to modify this playlist");
        }

        Song song = songRepository.findById(songId)
                                  .orElseThrow(() -> new ResourceNotFoundException("Song not found with id " + songId));

        playlist.getSongs().remove(song);
        return playlistRepository.save(playlist);
    }
}
