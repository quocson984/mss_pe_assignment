package org.example.msaccount_se182727.service;

import org.example.msaccount_se182727.config.JwtProvider;
import org.example.msaccount_se182727.dto.request.LoginRequest;
import org.example.msaccount_se182727.dto.request.RegisterRequest;
import org.example.msaccount_se182727.dto.response.LoginResponse;
import org.example.msaccount_se182727.entity.Account;
import org.example.msaccount_se182727.exception.BusinessException;
import org.example.msaccount_se182727.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AccountService implements IAccountService{
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtProvider jwtProvider;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        Account acc = accountRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new BusinessException("Email is incorrect"));
        if (!acc.isActive()){
            throw new BusinessException("Account is inactive. Please contact admin.");
        }

        if(!passwordEncoder.matches(loginRequest.getPassword(),acc.getPassword())){
            throw new BusinessException("Password is incorrect");
        }

        String token = jwtProvider.generateToken(acc);
        return new LoginResponse(token, acc);
    }

    @Override
    public LoginResponse register(RegisterRequest registerRequest) {
        Account account = new Account();
        account.setEmail(registerRequest.getEmail());
        account.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        account.setRole(registerRequest.getRole());
        account.setUsername(registerRequest.getUsername());
        account.setActive(true);
        accountRepository.save(account);

        return new LoginResponse(jwtProvider.generateToken(account),account);
    }
}
