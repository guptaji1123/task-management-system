package com.guptaji.taskManagementSystem.CONTROLLER;

import com.guptaji.taskManagementSystem.DTO.LoginRequestDTO;
import com.guptaji.taskManagementSystem.DTO.LoginResponseDTO;
import com.guptaji.taskManagementSystem.DTO.RegistrationResponseDTO;
import com.guptaji.taskManagementSystem.SERVICE.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/registration")
    public ResponseEntity<RegistrationResponseDTO> registration(@RequestBody LoginRequestDTO loginRequestDTO) throws Exception {
        return ResponseEntity.ok(userService.registration(loginRequestDTO));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) {
        return ResponseEntity.ok(userService.login(loginRequestDTO));
    }
}