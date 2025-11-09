package org.example.msaccount_se182727.config;

import org.example.msaccount_se182727.entity.Account;
import org.example.msaccount_se182727.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitialize {
    @Autowired
    PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner init(AccountRepository accountRepository) {
        return args -> {
            Account account = new Account();
            account.setUsername("adminsys");
            account.setEmail("admin@blindboxes.vn");
            account.setPassword(passwordEncoder.encode("@2"));
            account.setRole(1);
            account.setActive(true);
            accountRepository.save(account);

            Account account2 = new Account();
            account2.setUsername("johndoe");
            account2.setEmail("john@blindboxes.vn");
            account2.setPassword(passwordEncoder.encode("@2"));
            account2.setRole(4);
            account2.setActive(true);
            accountRepository.save(account2);

            Account account3 = new Account();
            account3.setUsername("modmichel");
            account3.setEmail("michel@blindboxes.vn");
            account3.setPassword(passwordEncoder.encode("@2"));
            account3.setRole(2);
            account3.setActive(true);
            accountRepository.save(account3);

            Account account4 = new Account();
            account4.setUsername("vanvan");
            account4.setEmail("vanvan@blindboxes.vn");
            account4.setPassword(passwordEncoder.encode("@2"));
            account4.setRole(4);
            account4.setActive(false);
            accountRepository.save(account4);

            Account account5 = new Account();
            account5.setUsername("devops");
            account5.setEmail("dev@blindboxes.vn");
            account5.setPassword(passwordEncoder.encode("@2"));
            account5.setRole(3);
            account5.setActive(true);
            accountRepository.save(account5);
        };
    }
}
