
package trading.stimulation.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;


@RestController
public class WalletController {

    private double balance = 50000;

    @GetMapping("/wallet")
    public String wallet(Model model) {
        model.addAttribute("balance", balance);
        return "wallet";
    }

    @PostMapping("/wallet/add")
    public String addFunds(@RequestParam double amount) {
        balance += amount;
        return "redirect:/wallet";
    }
}
