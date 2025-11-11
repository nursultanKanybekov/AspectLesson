package com.example.aspectproject.controller;

import com.example.aspectproject.entity.Account;
import com.example.aspectproject.service.BankService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/bank")
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping("/accounts")
    public Map<String, Account> getAll() {
        return bankService.getAllAccounts();
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam String from,
                           @RequestParam String to,
                           @RequestParam double amount) {
        bankService.transfer(from, to, amount);
        return "Тарнзакция ийгиликтүү!";
    }
}
