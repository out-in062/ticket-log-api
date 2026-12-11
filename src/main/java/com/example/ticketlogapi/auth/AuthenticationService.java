package com.example.ticketlogapi.auth;

import com.example.ticketlogapi.dto.AuthRequest;
import com.example.ticketlogapi.dto.AuthResponse;
import com.example.ticketlogapi.dto.User;
import com.example.ticketlogapi.exception.LoginArgumentNotValidException;
import com.example.ticketlogapi.exception.UserRegistrationException;
import com.example.ticketlogapi.mapper.UserMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationService(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserMapper userMapper,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(AuthRequest request) {
        // 登録時の未入力やユーザー名重複はGlobalExceptionHandlerで400を返す
        if (request.getUsername() == null || request.getUsername().isBlank()) {
            throw new UserRegistrationException("username is empty");
        }
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new UserRegistrationException("password is empty");
        }

        Optional<User> existingUser = userMapper.findByUsername(request.getUsername());
        if (existingUser.isPresent()) {
            throw new UserRegistrationException("username already exists");
        }

        // パスワードはBCryptでハッシュ化してからDBに保存する
        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        userMapper.insert(newUser);

        String token = jwtService.generateToken(newUser.getUsername());
        AuthResponse response = new AuthResponse();
        response.setToken(token);
        return response;
    }

    public AuthResponse login(AuthRequest request) {
        if (request.getUsername() == null || request.getUsername().isBlank()) {
            throw new LoginArgumentNotValidException("username is empty");
        }
        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new LoginArgumentNotValidException("password is empty");
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String token = jwtService.generateToken(request.getUsername());
        AuthResponse response = new AuthResponse();
        response.setToken(token);
        return response;
    }
}
