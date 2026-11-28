// Yuansheng Xin | S1580870
package com.bit235.wikilogin.service;

import com.bit235.wikilogin.repository.AccountRepository;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    private final AccountRepository accounts;

    // Spring supplies the repository that owns the fixed account.
    public LoginService(AccountRepository accounts) {
        this.accounts = accounts;
    }

    public boolean matches(String username, String password) {
        // Look up the exact username, then compare the supplied password.
        String expectedPassword = accounts.findPassword(username);
        return expectedPassword != null && expectedPassword.equals(password);
    }
}
