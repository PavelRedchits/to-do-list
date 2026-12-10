package ru.codekitchen.controller.secure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.codekitchen.entity.User;
import ru.codekitchen.entity.UserRole;
import ru.codekitchen.service.UserService;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class PrivateAdminController {

    private final UserService userService;

    @Autowired
    public PrivateAdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String getManagementPage(Model model) {
        User user = userService.getCurrentUser();

        model.addAttribute("userName", user.getName());
        if (user.isSuperAdmin()) {
            List<User> candidatesToDelete = userService.findAllByRole(Arrays.asList(UserRole.USER, UserRole.ADMIN));
            List<User> candidatesToUpgrade = candidatesToDelete.stream()
                    .filter(User::isSimpleUser)
                    .toList();
            model.addAttribute("candidatesToDelete", candidatesToDelete);
            model.addAttribute("candidatesToUpgrade", candidatesToUpgrade);
        } else {
            List<User> candidatesToDelete = userService.findAllByRole(Collections.singleton(UserRole.USER));
            model.addAttribute("candidatesToDelete", candidatesToDelete);

        }

        return "private/admin/management-page";
    }

    @PostMapping("/delete-user")
    public String deleteUser(@RequestParam int id) {
        Optional<User> userToDeleteOptional = userService.findById(id);
        if (userToDeleteOptional.isEmpty()) {
            return "redirect:/admin";
        }

        User currentUser = userService.getCurrentUser();
        User userToDelete = userToDeleteOptional.get();

        if (userToDelete.isSuperAdmin() || (userToDelete.isAdmin() && !currentUser.isSuperAdmin())) {
            return "redirect:/admin";
        }
        userService.deleteById(id);
        return "redirect:/admin";
    }
}
