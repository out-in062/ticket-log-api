package com.example.ticketlogapi.exception.handler;

import com.example.ticketlogapi.exception.LoginArgumentNotValidException;
import com.example.ticketlogapi.exception.UserRegistrationException;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LoginArgumentNotValidException.class)
    public ResponseEntity<String> handleLoginArgumentNotValid(LoginArgumentNotValidException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(UserRegistrationException.class)
    public ResponseEntity<String> handleUserRegistration(UserRegistrationException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    // 対象レコードが見つからない場合は404 Not Foundを返す
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity handleNotFound(NoSuchElementException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "NotFound", "message", e.getMessage()));
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity handleBadCredentials(BadCredentialsException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of(
                        "error", "BadCredentials",
                        "message", "Invalid username or password"
                ));
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity handleExpiredJwt(ExpiredJwtException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "TokenExpired", "message", "JWT token has expired"));
    }

    @ExceptionHandler(SignatureException.class)
    public ResponseEntity handleSignature(SignatureException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "InvalidSignature", "message", "JWT signature is invalid"));
    }

    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity handleMalformed(MalformedJwtException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "MalformedToken", "message", "JWT token is malformed"));
    }
}
