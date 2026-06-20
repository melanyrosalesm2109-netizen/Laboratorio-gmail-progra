package edu.universidad.gmaildashboard.web;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class PageController {

    @GetMapping("/")
    public String home(Model model, @AuthenticationPrincipal OAuth2User principal) {
        model.addAttribute("loggedIn", principal != null);

        if (principal != null) {
            Object name = principal.getAttribute("name");
            model.addAttribute("name", name != null ? name : "Usuario");
        }

        return "home";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, @AuthenticationPrincipal OAuth2User principal) {

        if (principal == null) {
            return "redirect:/login";
        }

        Object name = principal.getAttribute("name");
        Object email = principal.getAttribute("email");
        Object picture = principal.getAttribute("picture");
        Object locale = principal.getAttribute("locale");

        model.addAttribute("name", name != null ? name : "No disponible");
        model.addAttribute("email", email != null ? email : "No disponible");
        model.addAttribute("picture", picture != null ? picture : "");
        model.addAttribute("locale", locale != null ? locale : "No disponible");

        model.addAttribute("now",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));

        return "dashboard";
    }
}