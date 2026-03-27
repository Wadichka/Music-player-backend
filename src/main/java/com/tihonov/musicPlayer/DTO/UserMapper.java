package com.tihonov.musicPlayer.DTO;

import com.tihonov.musicPlayer.model.Role;
import com.tihonov.musicPlayer.model.User;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class UserMapper {

    public User toUser(UserDTO userDTO){
        Set roles = new HashSet<Role>();
        roles.add("USER");
        return new User(userDTO.getUsername(), userDTO.getPassword(), roles);
    }
}
