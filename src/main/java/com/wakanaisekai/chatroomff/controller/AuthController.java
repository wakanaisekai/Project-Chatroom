package com.wakanaisekai.chatroomff.controller;

import com.wakanaisekai.chatroomff.dto.RegisterRequest;
import com.wakanaisekai.chatroomff.entity.User;
import com.wakanaisekai.chatroomff.repository.UserRepository;
import com.wakanaisekai.chatroomff.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserService userService, UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userService = userService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password, HttpSession session){
        User user  = userRepository.findByUsernameIgnoreCase(username).orElseThrow(()-> new UsernameNotFoundException("Invalid Username or Password"));
        if (user == null || !user.getPasswordHash().equals(passwordEncoder.encode(password))){
            return "redirect:/login.html?error=true";
        }
        session.setAttribute("username", username);

        return "redirect:/index.html";

    }

    @GetMapping("/api/me")
    @ResponseBody
    public ResponseEntity<?> currentUser(HttpSession session){
        String username = (String) session.getAttribute("username");
        if (username == null){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return ResponseEntity.ok(Map.of("username", username));
    }


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request){
        User savedUser = userService.Register(request);

        return ResponseEntity.ok(
                Map.of(
                        "id", savedUser.getId(),
                        "message","User registerd successfully",
                        "username", savedUser.getUsername()
                )
        );
    }
}
