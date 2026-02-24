package be.thomasmore.party.controllers;



import be.thomasmore.party.repositories.ServiceProviderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Scanner;

@Controller
public class ServiceProviderController {
    private final ServiceProviderRepository serviceProviderRepository;

    public ServiceProviderController(ServiceProviderRepository serviceProviderRepository) {
        this.serviceProviderRepository = serviceProviderRepository;
    }

    @GetMapping( "/providers")
    public String list(Model model) {

        model.addAttribute("providers", serviceProviderRepository.findAll());
        return "provider-list";


}

    @GetMapping("/providers/{id}")
    public String detail(@PathVariable Long id, Model model) {
        var provider = serviceProviderRepository.findById(id).orElseThrow();
        model.addAttribute("provider", provider);
        return "provider-detail";
    }
}