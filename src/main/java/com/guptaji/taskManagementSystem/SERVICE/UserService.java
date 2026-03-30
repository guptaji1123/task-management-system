package com.guptaji.taskManagementSystem.SERVICE;

import com.guptaji.taskManagementSystem.DTO.LoginRequestDTO;
import com.guptaji.taskManagementSystem.DTO.LoginResponseDTO;
import com.guptaji.taskManagementSystem.DTO.RegistrationResponseDTO;

public interface UserService {
    RegistrationResponseDTO registration(LoginRequestDTO loginRequestDTO) throws Exception;

    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
}