package trading.stimulation.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import trading.stimulation.User;
import trading.stimulation.Portfolio;
import java.util.List;
@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long>{
    List<Portfolio> findByUser(User user);
}

