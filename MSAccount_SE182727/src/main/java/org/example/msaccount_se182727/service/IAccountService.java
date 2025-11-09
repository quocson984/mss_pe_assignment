package org.example.msaccount_se182727.service;

import org.example.msaccount_se182727.dto.request.LoginRequest;
import org.example.msaccount_se182727.dto.request.RegisterRequest;
import org.example.msaccount_se182727.dto.response.LoginResponse;

public interface IAccountService {
    LoginResponse login(LoginRequest loginRequest);

    LoginResponse register(RegisterRequest registerRequest);
}
