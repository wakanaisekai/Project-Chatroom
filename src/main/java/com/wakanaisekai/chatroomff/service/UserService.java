package com.wakanaisekai.chatroomff.service;

import com.wakanaisekai.chatroomff.dto.RegisterRequest;
import com.wakanaisekai.chatroomff.entity.User;
import com.wakanaisekai.chatroomff.repository.UserRepository;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User Register(RegisterRequest request){
        String username = request.getUsername();

        if(username.isEmpty()){
            throw new RuntimeException("Username cannot be Empty BROOOOOOOOO!");
        }

        if (request.getPassword() == null || request.getPassword().length() < 6){
            throw new RuntimeException("Dont be lazy! put some strength behind that password DUDE !");
        }

        if (userRepository.existsByUsernameIgnoreCase(username)){
            throw new RuntimeException("Nice try, try again be more creative :)");
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        User user = new User(username, encodedPassword);
        userRepository.save(user);
        return user;
    }
}
