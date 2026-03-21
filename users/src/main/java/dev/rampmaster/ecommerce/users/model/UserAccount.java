package dev.rampmaster.ecommerce.users.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserAccount {

    private String id;
    private String username;
    private String email;
    private String role;
    private boolean active;

}

