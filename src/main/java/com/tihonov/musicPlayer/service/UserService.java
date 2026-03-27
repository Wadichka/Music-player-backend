package com.tihonov.musicPlayer.service;

import com.tihonov.musicPlayer.model.Role;
import com.tihonov.musicPlayer.model.User;
import com.tihonov.musicPlayer.repository.RoleRepository;
import com.tihonov.musicPlayer.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public User findById(long id) {
        return userRepository.findById(id).orElse(null);
    }

    public boolean saveUser(User user) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            return false;
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role userRole = roleRepository.findByName("USER"); // Ищем роль "USER"
        user.setRoles(Collections.singleton(userRole)); // Назначаем одну роль
        userRepository.save(user);
        return true;
    }

    public User login(User user) {
        User userFromBase = userRepository.findByUsername(user.getUsername());
        if(userFromBase == null){
            throw new RuntimeException("Such user does not exist");
        }
        if(!passwordEncoder.matches(user.getPassword(), userFromBase.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        return userFromBase;
    }

    public User validateUser(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user; // Пользователь найден и пароль совпадает
        }
        return null; // Неверные учетные данные
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
