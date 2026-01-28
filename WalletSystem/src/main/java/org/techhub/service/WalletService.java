package org.techhub.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.techhub.entity.Transaction;
import org.techhub.entity.User;
import org.techhub.entity.Wallet;
import org.techhub.repository.TransactionRepository;
import org.techhub.repository.WalletRepository;

import java.time.LocalDateTime;

@Service
public class WalletService {

    private final WalletRepository walletRepo;
    private final TransactionRepository txRepo;

    public WalletService(WalletRepository walletRepo, TransactionRepository txRepo) {
        this.walletRepo = walletRepo;
        this.txRepo = txRepo;
    }

    public Wallet getWallet(User user) {
        return walletRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));
    }

    @Transactional
    public Transaction addMoney(User user, Double amount, String key) {
        return txRepo.findByIdempotencyKey(key)
                .orElseGet(() -> {
                    Wallet wallet = getWallet(user);
                    wallet.setBalance(wallet.getBalance() + amount);

                    Transaction tx = new Transaction();
                    tx.setToWallet(wallet.getId());
                    tx.setAmount(amount);
                    tx.setType("ADD");
                    tx.setStatus("SUCCESS");
                    tx.setIdempotencyKey(key);
                    tx.setCreatedAt(LocalDateTime.now());

                    walletRepo.save(wallet);
                    return txRepo.save(tx);
                });
    }

    @Transactional
    public Transaction transfer(User sender, Long receiverWalletId, Double amount, String key) {
        return txRepo.findByIdempotencyKey(key)
                .orElseGet(() -> {
                    Wallet senderWallet = walletRepo.lockWallet(getWallet(sender).getId());
                    Wallet receiverWallet = walletRepo.lockWallet(receiverWalletId);

                    if (senderWallet.getBalance() < amount) {
                        throw new RuntimeException("Insufficient balance");
                    }

                    senderWallet.setBalance(senderWallet.getBalance() - amount);
                    receiverWallet.setBalance(receiverWallet.getBalance() + amount);

                    Transaction tx = new Transaction();
                    tx.setFromWallet(senderWallet.getId());
                    tx.setToWallet(receiverWallet.getId());
                    tx.setAmount(amount);
                    tx.setType("TRANSFER");
                    tx.setStatus("SUCCESS");
                    tx.setIdempotencyKey(key);
                    tx.setCreatedAt(LocalDateTime.now());

                    walletRepo.save(senderWallet);
                    walletRepo.save(receiverWallet);
                    return txRepo.save(tx);
                });
    }
}
