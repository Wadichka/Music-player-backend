package com.tihonov.musicPlayer.repository;

import com.tihonov.musicPlayer.model.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtistRepository extends JpaRepository<Artist, Long> {
    Artist findByTitle(String title);
}
