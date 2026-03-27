package com.tihonov.musicPlayer.repository;

import com.tihonov.musicPlayer.model.Album;
import com.tihonov.musicPlayer.model.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrackRepository extends JpaRepository<Track, Long> {
    List<Track> findByAlbum(Album album);
}
