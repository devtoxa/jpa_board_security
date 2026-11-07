package com.example.jpa_board_security.service;

import com.example.jpa_board_security.dto.UserDTO;
import com.example.jpa_board_security.entity.User;
import com.example.jpa_board_security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void register(UserDTO userDTO) {
        userRepository.save(User.builder()
                .username(userDTO.getUsername())
                .email(userDTO.getEmail())
                .password(passwordEncoder.encode(userDTO.getPassword()))
                .build());
    }


}
