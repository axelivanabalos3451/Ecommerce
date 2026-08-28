package com.axel.tienda.user.controller;

import com.axel.tienda.user.dto.UserLoginRequest;
import com.axel.tienda.user.dto.UserRegisterRequest;
import com.axel.tienda.user.dto.UserResponse;
import com.axel.tienda.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse>register(@Valid @RequestBody UserRegisterRequest request)
    {
    UserResponse userResponse= userService.register(request);
    return ResponseEntity.ok(userResponse);
    }
    @PostMapping("/login")
    public ResponseEntity<UserResponse>login(@RequestBody UserLoginRequest request)
    {
        UserResponse userResponse = userService.login(request);
        return ResponseEntity.ok(userResponse);

    }

}
