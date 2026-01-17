
package trading.stimulation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import trading.stimulation.*;
import trading.stimulation.repository.*;
import java.time.LocalDate;
import java.util.List;

@Service
public class TradeService {
    @Autowired private UserRepository userRepository;
    @Autowired private WalletRepository walletRepository;
    @Autowired private PortfolioRepository portfolioRepository;
    @Autowired private TransactionRepository transactionRepository;

    @Transactional
    public String buyStock(Long userId, String stockName, int qty, double price) {
        User user = userRepository.findById(userId).orElseThrow();
        Wallet wallet = user.getWallet();
        double cost = qty * price;

        if (wallet.getBalance() < cost) return "Insufficient Funds";

        wallet.setBalance(wallet.getBalance() - cost);
        
        // Save Transaction Record
        Transaction tx = new Transaction();
        tx.setUser(user); tx.setStockName(stockName);
        tx.setQuantity(qty); tx.setPrice(price); tx.setDate(LocalDate.now());
        transactionRepository.save(tx);

        // Update Portfolio
        Portfolio portfolio = new Portfolio();
        portfolio.setUser(user); portfolio.setStockName(stockName);
        portfolio.setQuantity(qty); portfolio.setBuyPrice(price);
        portfolioRepository.save(portfolio);

        return "Trade Successful";
    }

    public List<Portfolio> getPortfolio(Long userId) {
        User user = new User(); user.setId(userId);
        return portfolioRepository.findByUser(user);
    }
}