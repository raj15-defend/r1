
package trading.stimulation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import trading.stimulation.Stock;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

}