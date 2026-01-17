
package trading.stimulation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import trading.stimulation.*;
import trading.stimulation.repository.*;

@Service
public class UserService {
    @Autowired private UserRepository userRepository;
    @Autowired private WalletRepository walletRepository;

    public User createUser(User user) {
        // Initialize wallet for new user
        Wallet wallet = new Wallet();
        wallet.setBalance(1000.0); // Default starting balance
        wallet.setUser(user);
        user.setWallet(wallet);
        return userRepository.save(user);
    }

    public Wallet getWallet(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        return user.getWallet();
    }
}