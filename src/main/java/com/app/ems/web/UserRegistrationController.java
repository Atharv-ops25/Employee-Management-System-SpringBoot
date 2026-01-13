package com.app.ems.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.app.ems.service.UserService;
import com.app.ems.dto.UserRegistrationDto;
import com.app.ems.model.User;

@Controller
@RequestMapping("/registration")
public class UserRegistrationController {

    private UserService userService;

    public UserRegistrationController(UserService userService) {
        super();
        this.userService = userService;
    }

    // Create the empty object for the form
    @ModelAttribute("user")
    public UserRegistrationDto userRegistrationDto() {
        return new UserRegistrationDto();
    }

    // Show the form
    @GetMapping
    public String showRegistrationForm() {
        return "registration";
    }

    // Process the form (THE ONLY POST METHOD)
    @PostMapping
    public String registerUserAccount(@ModelAttribute("user") @Valid UserRegistrationDto registrationDto, 
                                      BindingResult result) {
        
        // 1. Custom Check: Does this email already exist?
        User existing = userService.findByEmail(registrationDto.getEmail());
        if (existing != null) {
            result.rejectValue("email", null, "There is already an account registered with that email");
        }

        // 2. Validation Errors: Did they type a bad password or empty name?
        // If yes, return to the form (the HTML will show the red error messages)
        if (result.hasErrors()) {
            return "registration";
        }

        // 3. Success: Save to database
        userService.save(registrationDto);
        return "redirect:/registration?success";
    }
}