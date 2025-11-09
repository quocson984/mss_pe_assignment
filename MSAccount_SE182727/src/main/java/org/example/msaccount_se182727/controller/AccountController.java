package org.example.msaccount_se182727.controller;

import org.example.msaccount_se182727.dto.request.LoginRequest;
import org.example.msaccount_se182727.dto.request.RegisterRequest;
import org.example.msaccount_se182727.dto.response.LoginResponse;
import org.example.msaccount_se182727.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(accountService.login(loginRequest));
    }

    @PostMapping("/register")
    public ResponseEntity<LoginResponse>  register(@RequestBody RegisterRequest registerRequest){
        return ResponseEntity.ok().body(accountService.register(registerRequest));
    }
}
