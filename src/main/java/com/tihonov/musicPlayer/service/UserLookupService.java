package com.tihonov.musicPlayer.service;

import com.tihonov.musicPlayer.model.User;
import com.tihonov.musicPlayer.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserLookupService {
    @Autowired
    UserRepository userRepository;
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
