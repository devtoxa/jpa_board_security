package com.example.jpa_board_security.service;

import com.example.jpa_board_security.dto.UserDTO;

public interface UserService {
    //회원추가
    void register(UserDTO userDTO);
}
