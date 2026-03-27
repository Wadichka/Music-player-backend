package com.tihonov.musicPlayer.controller;

import com.tihonov.musicPlayer.model.User;
import com.tihonov.musicPlayer.security.JwtTokenUtil;
import com.tihonov.musicPlayer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Base64;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtTokenUtil tokenUtil;

    @GetMapping("/profile")
    public ResponseEntity<User> getProfile(@RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        try {
            Long userId = tokenUtil.extractUserIdFromToken(token);
            return ResponseEntity.ok(userService.findById(userId));
        } catch (Exception e) {
            return ResponseEntity.status(401).build();
        }
    }

}
