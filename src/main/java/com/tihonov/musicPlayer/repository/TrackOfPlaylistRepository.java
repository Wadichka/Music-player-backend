package com.tihonov.musicPlayer.repository;

import com.tihonov.musicPlayer.model.Track;
import com.tihonov.musicPlayer.model.TrackOfPlaylist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrackOfPlaylistRepository extends JpaRepository<TrackOfPlaylist, Long> {
    List<Track> findByPlaylist(Long playlistId);

    Long findByPlaylistAndTrack(Long playlistId, Long id);
}
