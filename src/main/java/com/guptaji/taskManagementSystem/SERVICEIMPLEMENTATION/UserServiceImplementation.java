package com.guptaji.taskManagementSystem.SERVICEIMPLEMENTATION;

import com.guptaji.taskManagementSystem.DTO.LoginRequestDTO;
import com.guptaji.taskManagementSystem.DTO.LoginResponseDTO;
import com.guptaji.taskManagementSystem.DTO.RegistrationResponseDTO;
import com.guptaji.taskManagementSystem.MODEL.User;
import com.guptaji.taskManagementSystem.REPOSITORY.UserRepository;
import com.guptaji.taskManagementSystem.SECURITY.AuthUtil;
import com.guptaji.taskManagementSystem.SERVICE.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImplementation implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private AuthUtil authUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public RegistrationResponseDTO registration(LoginRequestDTO loginRequestDTO) throws Exception {
        User user = userRepository.findByUsername(loginRequestDTO.getUsername()).orElse(null);
        if (user != null) throw new IllegalAccessException("User Already Exists");
        user = userRepository.save(User.builder()
                .username(loginRequestDTO.getUsername())
                .password(passwordEncoder.encode(loginRequestDTO.getPassword()))
                .build());
        return new RegistrationResponseDTO(user.getId(), user.getUsername());
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword()));
        User user = (User) authentication.getPrincipal();
        String token = authUtil.generateAccessToken(user);
        return new LoginResponseDTO(token, user.getId());
    }
}