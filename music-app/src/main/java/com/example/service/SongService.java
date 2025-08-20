package com.example.service;

import com.example.entity.Song;
import com.example.entity.User;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface SongService {
    Song addSong(Song song, MultipartFile file, User uploadedBy) throws IOException;

    List<Song> getAllSongs();

    List<Song> searchSongs(String query);

    List<Song> findByTitle(String title);

    List<Song> findByArtist(String artist);

    List<Song> findByGenre(String genre);
}
