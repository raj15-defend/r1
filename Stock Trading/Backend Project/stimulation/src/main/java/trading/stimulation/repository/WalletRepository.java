package trading.stimulation.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import trading.stimulation.Wallet;
import trading.stimulation.User;
@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Wallet findbyUser(User user);
}

