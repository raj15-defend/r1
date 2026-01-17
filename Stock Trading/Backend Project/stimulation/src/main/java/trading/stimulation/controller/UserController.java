package trading.stimulation.controller;



import org.springframework.web.bind.annotation.*;



@RestController
public class UserController {

    @GetMapping("/")
    public String showLogin() {
        return "index"; // index.html
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        // TODO: validate user from DB later
        if(username.equals("admin") && password.equals("admin")) {
            return "redirect:/dashboard";
        }
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}
