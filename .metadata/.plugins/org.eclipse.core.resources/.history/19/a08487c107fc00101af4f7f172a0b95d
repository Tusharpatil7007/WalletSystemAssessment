package org.techhub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.techhub.entity.User;
import org.techhub.entity.Wallet;
import org.techhub.repository.UserRepository;
import org.techhub.repository.WalletRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private WalletRepository walletRepo;

    private PasswordEncoder encoder = new BCryptPasswordEncoder();

    public void register(String email, String password) {

        User user = new User();
        user.setEmail(email);
        user.setPassword(encoder.encode(password));
        user.setRole("USER");

        userRepo.save(user);

        Wallet wallet = new Wallet();
        wallet.setUser(user);
        wallet.setBalance(0.0);

        walletRepo.save(wallet);
    }
}
