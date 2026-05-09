package com.week_lab07_01.auth.domain;

import com.week_lab07_01.auth.dto.SignUpRequest;
import com.week_lab07_01.auth.dto.SignUpResponse;
import com.week_lab07_01.auth.dto.SignInRequest;
import com.week_lab07_01.auth.dto.TokenResponse;
import com.week_lab07_01.auth.components.JwtService;
import com.week_lab07_01.user.domain.User;
import com.week_lab07_01.user.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public SignUpResponse signUp(SignUpRequest request) {
        if (userRepository.findByEmail(request.email()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }

        User user = new User(
                request.email(),
                passwordEncoder.encode(request.password()),
                request.firstName(),
                request.lastName()
        );

        User savedUser = userRepository.save(user);
        return new SignUpResponse(savedUser.getId());
    }

    public TokenResponse login(SignInRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Unknown email"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Incorrect password");
        }

        return new TokenResponse(jwtService.generateToken(user.getEmail()));
    }
}
