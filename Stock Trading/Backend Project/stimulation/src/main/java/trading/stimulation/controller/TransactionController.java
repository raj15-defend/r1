package trading.stimulation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TransactionController {

    @GetMapping("/transactions")
    public String transactions() {
        return "transaction"; // loads transaction.html
    }
}