package com.tihonov.musicPlayer.repository;

import com.tihonov.musicPlayer.model.AuthorOfTrack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorOfTrackRepository extends JpaRepository<AuthorOfTrack, Long> {
}
