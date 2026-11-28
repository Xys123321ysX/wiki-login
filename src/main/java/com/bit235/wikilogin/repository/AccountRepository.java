// Yuansheng Xin | S1580870
package com.bit235.wikilogin.repository;

import java.util.Map;
import org.springframework.stereotype.Repository;

// This exercise uses a single in-memory account.
@Repository
public class AccountRepository {
    private final Map<String, String> accounts = Map.of("yuansheng", "123");

    // An unknown username has no stored password and returns null.
    public String findPassword(String username) {
        return accounts.get(username);
    }
}
