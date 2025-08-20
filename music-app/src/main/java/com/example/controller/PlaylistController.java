package com.example.controller;

import com.example.entity.ApiResponse;
import com.example.entity.Playlist;
import com.example.service.PlaylistService;
import com.example.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/playlists")
public class PlaylistController {
    private final PlaylistService playlistService;
    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Playlist>>> getUserPlaylists(Principal principal) {
        try {
            var user = userService.getCurrentUser(principal);
            List<Playlist> playlists = playlistService.getUserPlaylists(user);
            return ResponseEntity.ok(new ApiResponse<>(playlists, "Playlists retrieved successfully", true));
        }
        catch (Exception e) {
            return ResponseEntity
                    .badRequest()
                    .body(new ApiResponse<>(null, "Failed to retrieve playlists: " + e.getMessage(), false));
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Playlist>> createPlaylist(@Valid @RequestBody Playlist playlist, Principal principal) {
        try {
            var user = userService.getCurrentUser(principal);
            Playlist createdPlaylist = playlistService.createPlaylist(playlist, user);
            return ResponseEntity.ok(new ApiResponse<>(createdPlaylist, "Playlist created successfully", true));
        }
        catch (Exception e) {
            return ResponseEntity
                    .badRequest()
                    .body(new ApiResponse<>(null, "Failed to create playlist: " + e.getMessage(), false));
        }
    }

    @PostMapping("/{playlistId}/songs/{songId}")
    public ResponseEntity<ApiResponse<Playlist>> addSongToPlaylist(@PathVariable Long playlistId, @PathVariable Long songId, Principal principal) {
        try {
            var user = userService.getCurrentUser(principal);
            Playlist updatedPlaylist = playlistService.addSongToPlaylist(playlistId, songId, user);
            return ResponseEntity.ok(new ApiResponse<>(updatedPlaylist, "Song added to playlist successfully", true));
        }
        catch (Exception e) {
            return ResponseEntity
                    .badRequest()
                    .body(new ApiResponse<>(null, "Failed to add song to playlist: " + e.getMessage(), false));
        }
    }

    @DeleteMapping("/{playlistId}/songs/{songId}")
    public ResponseEntity<ApiResponse<Playlist>> removeSongFromPlaylist(@PathVariable Long playlistId, @PathVariable Long songId, Principal principal) {
        try {
            var user = userService.getCurrentUser(principal);
            Playlist updatedPlaylist = playlistService.removeSongFromPlaylist(playlistId, songId, user);
            return ResponseEntity.ok(new ApiResponse<>(updatedPlaylist, "Song removed from playlist successfully", true));
        }
        catch (Exception e) {
            return ResponseEntity
                    .badRequest()
                    .body(new ApiResponse<>(null, "Failed to remove song from playlist: " + e.getMessage(), false));
        }
    }
}