package com.medicinesystem.config;

import com.medicinesystem.model.User;
import com.medicinesystem.security.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class CurrentUserAdvice {

    @ModelAttribute
    public void addCurrentUser(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof CustomUserDetails) {
            CustomUserDetails cud = (CustomUserDetails) auth.getPrincipal();
            User user = cud.getUser();
            model.addAttribute("currentUser", user);
            model.addAttribute("currentUsername", user.getUsername());
            model.addAttribute("currentUserFullName", user.getFullName());
            model.addAttribute("currentUserEmail", user.getEmail());
            model.addAttribute("currentUserRole", user.getRole() != null ? user.getRole().name() : null);
        }
    }
}
