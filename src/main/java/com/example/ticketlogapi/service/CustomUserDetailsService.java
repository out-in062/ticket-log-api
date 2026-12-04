package com.example.ticketlogapi.service;

import com.example.ticketlogapi.dto.User;
import com.example.ticketlogapi.mapper.UserMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

// ユーザー名をもとにDBからユーザー情報を読み込みUserDetailsServiceへ渡す
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserMapper userMapper;

    public CustomUserDetailsService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> userOpt = userMapper.findByUsername(username);
        User user = userOpt.orElseThrow(() -> new UsernameNotFoundException(username + " is not found"));
        return new CustomUserDetails(user);
    }
}
