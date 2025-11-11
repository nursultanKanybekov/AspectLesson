package com.example.aspectproject.controller;

import com.example.aspectproject.service.BankService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BankWebController {

    private final BankService bankService;

    public BankWebController(BankService bankService) {
        this.bankService = bankService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("accounts", bankService.getAllAccounts());
        return "index";
    }

    @GetMapping("/transfer")
    public String transferPage() {
        return "transfer";
    }

    @PostMapping("/transfer")
    public String doTransfer(@RequestParam String from,
                             @RequestParam String to,
                             @RequestParam double amount,
                             Model model) {
        try {
            bankService.transfer(from, to, amount);
            model.addAttribute("message", "✅ Транзакция ийгиликтуу!");
        } catch (Exception e) {
            model.addAttribute("message", "❌ Ийгиликсиз " + e.getMessage());
        }
        model.addAttribute("accounts", bankService.getAllAccounts());
        return "index";
    }
}
