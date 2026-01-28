package org.techhub.controller;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.techhub.entity.Wallet;
import org.techhub.service.WalletService;

import jakarta.transaction.Transaction;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    @Autowired
    WalletService walletService;

    @PostMapping("/add")
    public Transaction add(@RequestHeader("Idempotency-Key") String key,
                           @RequestParam Double amount,
                           @AuthenticationPrincipal User user) {

        return (Transaction) walletService.addMoney((org.techhub.entity.User) user, amount, key);
    }

    @PostMapping("/transfer")
    public Transaction transfer(@RequestHeader("Idempotency-Key") String key,
                                @RequestParam Long toWallet,
                                @RequestParam Double amount,
                                @AuthenticationPrincipal User user) {

        return (Transaction) walletService.transfer((org.techhub.entity.User) user, toWallet, amount, key);
    }

    @GetMapping
    public Wallet wallet(@AuthenticationPrincipal User user) {
        return walletService.getWallet((org.techhub.entity.User) user);
    }
}

