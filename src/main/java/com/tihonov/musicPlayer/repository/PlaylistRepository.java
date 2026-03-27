package com.tihonov.musicPlayer.repository;

import com.tihonov.musicPlayer.model.Playlist;
import com.tihonov.musicPlayer.model.Track;
import com.tihonov.musicPlayer.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    //List<Playlist> findByUser(Long id);

    List<Playlist> findByOwner(User user);
}
