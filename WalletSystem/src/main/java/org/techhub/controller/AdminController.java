package org.techhub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.techhub.entity.Wallet;
import org.techhub.repository.TransactionRepository;
import org.techhub.repository.WalletRepository;

import jakarta.transaction.Transaction;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    WalletRepository walletRepo;

    @Autowired
    TransactionRepository txRepo;

    @GetMapping("/wallets")
    public List<Wallet> wallets() {
        return walletRepo.findAll();
    }

    @GetMapping("/transactions")
    public List<org.techhub.entity.Transaction> transactions() {
        return txRepo.findAll();
    }
}
