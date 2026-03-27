package com.tihonov.musicPlayer.controller;

import com.tihonov.musicPlayer.DTO.UserMapper;
import com.tihonov.musicPlayer.DTO.UserDTO;
import com.tihonov.musicPlayer.model.User;
import com.tihonov.musicPlayer.security.AuthResponse;
import com.tihonov.musicPlayer.security.JwtTokenUtil;
import com.tihonov.musicPlayer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.PATCH, RequestMethod.DELETE})
public class AuthController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserMapper mapper;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody UserDTO userDTO) {
        User user = mapper.toUser(userDTO);
        if (userService.login(user) != null) {
            String token = jwtTokenUtil.generateToken(user.getUsername());
            return ResponseEntity.ok(new AuthResponse(token));
        }

        return ResponseEntity.status(401).body("Invalid credentials");
    }

    @PostMapping("/auth/register")
    public ResponseEntity<AuthResponse> addUser(@RequestBody UserDTO userDTO) {
        User user = mapper.toUser(userDTO);
        if (userService.saveUser(user)) {
            String token = jwtTokenUtil.generateToken(user.getUsername());
            return ResponseEntity.ok(new AuthResponse(token));
        }

        return ResponseEntity.status(400).build();
    }
}
