package com.week_lab07_01.user.controller;

import com.week_lab07_01.auth.domain.AuthService;
import com.week_lab07_01.auth.dto.SignUpRequest;
import com.week_lab07_01.auth.dto.SignUpResponse;
import com.week_lab07_01.auth.dto.UserInfoDto;
import com.week_lab07_01.user.domain.User;
import com.week_lab07_01.user.dto.UserResponse;
import com.week_lab07_01.user.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/users")
public class UserController {
    private final AuthService authService;
    private final UserRepository userRepository;

    public UserController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<SignUpResponse> register(@Valid @RequestBody SignUpRequest request) {
        if (userRepository.findByEmail(request.email()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already registered");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.signUp(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getById(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return ResponseEntity.ok(UserResponse.from(user));
    }

    @GetMapping("/private")
    public ResponseEntity<UserInfoDto> getPrivateInfo() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserDetails principal = (UserDetails) auth.getPrincipal();
        return ResponseEntity.ok(new UserInfoDto(principal.getUsername()));
    }
}
