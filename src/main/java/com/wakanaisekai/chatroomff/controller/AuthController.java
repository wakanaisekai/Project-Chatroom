package com.wakanaisekai.chatroomff.controller;

import com.wakanaisekai.chatroomff.dto.RegisterRequest;
import com.wakanaisekai.chatroomff.entity.User;
import com.wakanaisekai.chatroomff.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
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
