package com.tihonov.musicPlayer.repository;

import com.tihonov.musicPlayer.model.Album;
import com.tihonov.musicPlayer.model.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlbumRepository extends JpaRepository<Album, Long> {
    List<Album> findByArtistId(Long id);

//    List<Album> findByArtist(Artist artist);
}
