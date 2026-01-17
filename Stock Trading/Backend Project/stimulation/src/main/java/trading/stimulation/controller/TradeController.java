
package trading.stimulation.controller;


import org.springframework.web.bind.annotation.*;




@RestController
public class TradeController {

    @GetMapping("/trade")
    public String showTradePage() {
        return "trade";
    }

    @PostMapping("/trade")
    public String executeTrade(@RequestParam String stockName,
                               @RequestParam int quantity) {

        // TODO: save trade logic
        System.out.println("Stock: " + stockName + ", Qty: " + quantity);

        return "redirect:/portfolio";
    }
}
