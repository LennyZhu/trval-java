package org.example.traveljava.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.traveljava.dto.UserLoginDTO;
import org.example.traveljava.dto.UserRegisterDTO;
import org.example.traveljava.service.UserService;
import org.example.traveljava.vo.LoginResultVO;
import org.example.traveljava.vo.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/login")
    public Result<LoginResultVO> login(@Valid @RequestBody UserLoginDTO dto) {
        LoginResultVO result = userService.login(dto.getUsername(), dto.getPassword());
        return Result.ok(result);
    }

    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody UserRegisterDTO dto) {
        userService.register(dto);
        return Result.ok();
    }
}
