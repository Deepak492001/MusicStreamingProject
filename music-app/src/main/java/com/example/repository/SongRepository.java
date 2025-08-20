package com.example.repository;

import com.example.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
    public interface SongRepository extends JpaRepository<Song, Long> {
        List<Song> findByTitle(String title);
        List<Song> findByArtist(String artist);
        List<Song> findByGenre(String genre);

        @Query("SELECT s FROM Song s WHERE LOWER(s.title) LIKE LOWER(concat('%', :query, '%')) OR " +
                "LOWER(s.artist) LIKE LOWER(concat('%', :query, '%')) OR " +
                "LOWER(s.genre) LIKE LOWER(concat('%', :query, '%'))")
        List<Song> search(@Param("query") String query);
    }
