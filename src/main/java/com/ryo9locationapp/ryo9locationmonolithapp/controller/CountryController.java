package com.ryo9locationapp.ryo9locationmonolithapp.controller;

import com.ryo9locationapp.ryo9locationmonolithapp.model.Country;
import com.ryo9locationapp.ryo9locationmonolithapp.service.ICountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@Controller
public class CountryController {

    @Autowired
    private ICountryService countryService;

    @GetMapping("/countries")
    public String showCountriesList(Model model) {
        model.addAttribute("countries", countryService.findAll());
        return "showcountries";
    }

    @GetMapping("/add-country")
    public String showAddCountryForm(Model model) {
        model.addAttribute("country", new Country());
        return "addcountry";
    }

    @PostMapping("/add-country")
    public String addCountry(@ModelAttribute Country country) {
        countryService.save(country);
        return "redirect:/countries";
    }

    @GetMapping("/show-country/{id}")
    public String showCountryDetails(@PathVariable long id, Model model) {
        Optional<Country> country = countryService.findById(id);
        if (country.isPresent()) {
            model.addAttribute("country", country.get());
            return "showcountry";
        }
        return "redirect:/countries";
    }

    @GetMapping("/edit-country/{id}")
    public String showEditCountryForm(@PathVariable long id, Model model) {
        Optional<Country> country = countryService.findById(id);
        if (country.isPresent()) {
            model.addAttribute("country", country.get());
            return "editcountry";
        }
        return "redirect:/countries";
    }

    @PostMapping("/edit-country/{id}")
    public String updateCountry(@PathVariable long id, @ModelAttribute Country country) {
        country.setId(id);
        countryService.save(country);
        return "redirect:/countries";
    }

    @GetMapping("/delete-country/{id}")
    public String deleteCountry(@PathVariable long id) {
        countryService.deleteById(id);
        return "redirect:/countries";
    }
}