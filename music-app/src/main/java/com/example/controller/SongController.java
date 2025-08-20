package com.example.controller;

import com.example.entity.ApiResponse;
import com.example.entity.Song;
import com.example.service.SongService;
import com.example.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.attribute.UserPrincipal;
import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/songs")
public class SongController {
    private final SongService songService;
 private  final UserService userService;

    @GetMapping
    public List<Song> getAllSongs() {
        return songService.getAllSongs();
    }

    @GetMapping("/search")
    public List<Song> searchSongs(@RequestParam String query) {
        return songService.searchSongs(query);
    }

    @GetMapping("/byTitle")
    public List<Song> getSongsByTitle(@RequestParam String title) {
        return songService.findByTitle(title);
    }

    @GetMapping("/byArtist")
    public List<Song> getSongsByArtist(@RequestParam String artist) {
        return songService.findByArtist(artist);
    }

    @GetMapping("/byGenre")
    public List<Song> getSongsByGenre(@RequestParam String genre) {
        return songService.findByGenre(genre);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Song>> addSong(
            @RequestPart Song song,
            @RequestPart MultipartFile file,
            Principal principal) {
        try {
            var user = userService.getCurrentUser(principal);
            Song newSong = songService.addSong(song, file, user);
            return ResponseEntity.ok(new ApiResponse<>(newSong, "Song added successfully", true));
        }  catch (Exception e) {
            return ResponseEntity.badRequest()
                                 .body(new ApiResponse<>(null, "Failed to add song: " + e.getMessage(), false));
        }
    }
}