package ru.codekitchen.controller.secure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.codekitchen.entity.User;
import ru.codekitchen.entity.UserRole;
import ru.codekitchen.service.UserService;

import java.util.Optional;

@Controller
@RequestMapping("super-admin")
public class PrivateSuperAdminController {

    private UserService userService;

    @Autowired
    public PrivateSuperAdminController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/make-user-admin")
    public String makeUserAdmin(@RequestParam int id) {
        Optional<User> userUpdateOptional = userService.findById(id);
        if (userUpdateOptional.isEmpty() || !userUpdateOptional.get().isSimpleUser()) {
            return "redirect:/admin";
        }
        userService.updateRole(id, UserRole.ADMIN);
        return "redirect:/admin";
    }
}
