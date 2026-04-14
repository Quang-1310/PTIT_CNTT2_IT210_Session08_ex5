package org.example.ptit_cntt2_it210_session08_ex5.controller;

import jakarta.validation.Valid;
import org.example.ptit_cntt2_it210_session08_ex5.model.dto.TourDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tour")
public class TourController {

    @GetMapping("/tour-form")
    public String showForm(Model model) {
        model.addAttribute("tourDto", new TourDto());
        return "tour-form";
    }

    @PostMapping("/tour-form")
    public String submitForm(@Valid @ModelAttribute("tourDto") TourDto tourDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "tour-form";
        }
        return "tour-form";
    }
}
