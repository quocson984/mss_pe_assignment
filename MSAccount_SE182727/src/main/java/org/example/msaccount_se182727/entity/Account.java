package org.example.msaccount_se182727.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer accountId;
    private String username;
    private String email;
    private String password;
    private Integer role; // Role: Administrator = 1; Moderator = 2; Developer = 3; Member=4
    private boolean isActive;
}
