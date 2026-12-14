package com.adam.user.domain;

import com.adam.user.domain.enums.AccountRole;
import com.adam.user.domain.enums.AccountStatus;
import com.adam.user.domain.valueobject.Email;
import com.adam.user.shared.exception.UnableToChangeException;
import lombok.Getter;
import lombok.Setter;

import java.util.Locale;
import java.util.UUID;

@Getter @Setter
public class Account {
    private final UUID id;
    private final String username;
    private Email email;
    private String password;
    private AccountStatus status;
    private AccountRole role;
    private Profile profile;

    public Account(UUID id,
                   String username,
                   String email,
                   String password,
                   Profile profileInfo) {

        if (username == null || username.isBlank())
            throw new IllegalArgumentException("Username cannot be null or blank");
        if (username.length() < 5 || username.length() > 50)
            throw new IllegalArgumentException("Username must be between 5 and 50 characters");
        if(username.contains(" "))
            throw new IllegalArgumentException("Username mustn't contain spaces");

        if (password == null || password.isBlank())
            throw new IllegalArgumentException("Password cannot be null or blank");


        this.id = id != null ? id : UUID.randomUUID();

        this.username = username.toLowerCase(Locale.ROOT);
        this.email = new Email(email);
        this.password = password;

        this.status = AccountStatus.ACTIVE;
        this.role = AccountRole.STANDARD;

        this.profile = profileInfo;
    }

    public void changeEmail(String newEmailContender) {
        this.setEmail(new Email(newEmailContender));
    }

    public void changePassword(String newPasswordHashed) {
        if (newPasswordHashed == null || newPasswordHashed.isBlank())
            throw new IllegalArgumentException("Password cannot be null or blank");

        this.setPassword(newPasswordHashed);
    }
}
