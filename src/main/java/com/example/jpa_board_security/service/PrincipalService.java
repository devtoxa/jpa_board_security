package com.example.jpa_board_security.service;

import com.example.jpa_board_security.config.auth.PrincipalUser;
import com.example.jpa_board_security.entity.User;
import com.example.jpa_board_security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PrincipalService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if (user == null) return null;
        // 사용자 user를 스플이 시큐리티가 인증한 User 전환
        PrincipalUser puser = new PrincipalUser(user);
        return puser;
    }
}
