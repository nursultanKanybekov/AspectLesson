package com.example.aspectproject.service;

import com.example.aspectproject.entity.Account;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class BankService {

    private final Map<String, Account> accounts = new HashMap<>();

    public BankService() {
        accounts.put("A001", new Account("Айжамал", 1000.0));
        accounts.put("B002", new Account("Аяна", 500.0));
        accounts.put("B003", new Account("Аяна", 500.0));
        accounts.put("B004", new Account("Аяна", 500.0));
        accounts.put("B005", new Account("Аяна", 500.0));
        accounts.put("B006", new Account("Аяна", 500.0));
        accounts.put("B007", new Account("Аяна", 500.0));
    }

    public Map<String, Account> getAllAccounts() {
        return accounts;
    }

    public void transfer(String fromId, String toId, double amount) {
        if (!accounts.containsKey(fromId) || !accounts.containsKey(toId)) {
            throw new IllegalArgumentException("Аккаунт табылбады");
        }

        Account from = accounts.get(fromId);
        Account to = accounts.get(toId);

        if (from.getBalance() < amount) {
            throw new IllegalArgumentException("Баланс жетишсиз");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
    }
}
