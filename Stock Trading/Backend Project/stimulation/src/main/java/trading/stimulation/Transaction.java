package trading.stimulation;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String stockName;
    private int quantity;
    private double price;
    private LocalDate date;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    // Correct Getters and Setters
    public void setStockName(String stockName) { this.stockName = stockName; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }
    public void setDate(LocalDate date) { this.date = date; }
    public void setUser(User user) { this.user = user; }
}