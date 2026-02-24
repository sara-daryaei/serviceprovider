package be.thomasmore.party.controllers;

import be.thomasmore.party.model.Venue;
import be.thomasmore.party.repositories.VenueRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@Controller
public class VenueController {

    private final VenueRepository venueRepository;

    public VenueController(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    @GetMapping({"/venuedetails", "/venuedetails/{id}"})
    public String venuedetails(@PathVariable(required = false) Integer id, Model model) {

        if (id == null) return "venuedetails";
            Optional<Venue> venueFromDb = venueRepository.findById(id);
            long count =venueRepository.count();
            if (venueFromDb.isPresent()) {
                model.addAttribute("venue", venueFromDb.get());
                model.addAttribute("prevId", id > 1 ? id - 1 : count);
                model.addAttribute("nexId", id < count ? id + 1 : 1);
            }


        return "venuedetails";
    }

    @GetMapping("/venuelist")
    public String venuelist(Model model) {
        final Iterable<Venue> allVenues = venueRepository.findAll();
        model.addAttribute("venues", allVenues);
        model.addAttribute("activePage", "venues");
        return "venuelist";
    }

}
