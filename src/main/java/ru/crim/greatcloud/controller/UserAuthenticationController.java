package ru.crim.greatcloud.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ru.crim.greatcloud.service.UserService;

//TODO: Валидация при вводе
@Controller
@RequiredArgsConstructor
public class UserAuthenticationController {

    private final UserService userService;

    @GetMapping("/sign-in")
    public String getLoginPage(){

        return "signInPage";
    }

    @GetMapping("/welcome")
    public String getWelcomePage(){

        return "welcomePage";
    }

    @GetMapping("/sign-up")
    public String getSignUpPage(){

        return "signUpPage";
    }

    @PostMapping("/sign-up")
    public String register(@ModelAttribute("username") String login, @ModelAttribute("password") String password, Model model){

        try{
            userService.createUser(login, password);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("regError", "User %s already exist".formatted(login));
            return "signUpPage";
        }

        return "redirect:/sign-in";
    }
}
