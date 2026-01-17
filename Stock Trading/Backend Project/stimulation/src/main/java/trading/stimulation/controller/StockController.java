
package trading.stimulation.controller;


import org.springframework.web.bind.annotation.*;




@RestController
public class StockController {

    @GetMapping("/portfolio")
    public String portfolio() {
        return "portfolio";
    }
}
