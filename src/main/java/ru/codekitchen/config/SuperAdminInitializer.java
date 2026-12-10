package ru.codekitchen.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.codekitchen.entity.User;
import ru.codekitchen.entity.UserRole;
import ru.codekitchen.repository.UserRepository;

@Component
public class SuperAdminInitializer implements CommandLineRunner {

    private static final String NAME = "Super Admin";
    private static final String EMAIL = "superadmin@todo.local";
    private static final String RAW_PASSWORD = "12345678";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public SuperAdminInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        userRepository.findByEmailIgnoreCase(EMAIL).ifPresentOrElse(
                user -> {
                    if (user.getRole() != UserRole.SUPER_ADMIN) {
                        user.setRole(UserRole.SUPER_ADMIN);
                    }
                },
                () -> {
                    userRepository.save(new User(
                            NAME, EMAIL, passwordEncoder.encode(RAW_PASSWORD), UserRole.SUPER_ADMIN));
                }
        );
    }
}