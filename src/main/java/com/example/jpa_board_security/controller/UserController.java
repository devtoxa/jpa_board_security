package com.example.jpa_board_security.controller;

import com.example.jpa_board_security.dto.UserDTO;
import com.example.jpa_board_security.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/login")
    public String login() {
        return "/user/login";
    }

    @GetMapping("/join")
    public String join() {
        return "/user/join";
    }

    @PostMapping("/join")
    @ResponseBody
    public String postJoin(@RequestBody UserDTO userDTO) {
        userService.register(userDTO);
        return "success";
    }

}
