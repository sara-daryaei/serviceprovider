package be.thomasmore.party.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class HomeController {

    @GetMapping({"/", "/home"})
    public String home(Model model) {

        int myCalculatedValue = 34 * 62;
        model.addAttribute("myCalculatedValue", myCalculatedValue);

        // navbar active
        model.addAttribute("activePage", "home");

        return "home";
    }

    @GetMapping("/about")
    public String about(Model model) {

        model.addAttribute("myName", "Anne Van Goethem");
        model.addAttribute("myStreet", "Koning Albertlaan 23");
        model.addAttribute("myCity", "Leuven");

        // navbar active
        model.addAttribute("activePage", "about");

        return "about";
    }

    @GetMapping("/pay")
    public String pay(Model model) {

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        model.addAttribute("today", formatter.format(now));
        model.addAttribute("payday",
                formatter.format(now.plusDays(30)));

        // navbar active
        model.addAttribute("activePage", "pay");
        boolean weekend =
                now.getDayOfWeek().getValue() >= 6; // 6=Saturday, 7=Sunday

        model.addAttribute("weekend", weekend);

        model.addAttribute("activePage", "pay");

        return "pay";
    }
}
