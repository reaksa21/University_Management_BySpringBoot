package myjava.university_management_system.config;

import myjava.university_management_system.model.auth.Role;
import myjava.university_management_system.model.auth.User;
import myjava.university_management_system.repository.RoleRepository;
import myjava.university_management_system.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class AppDataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AppDataSeeder(UserRepository userRepository,
                         RoleRepository roleRepository,
                         PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (userRepository.existsByUsernameIgnoreCase("admin")) {
            return;
        }
        Role adminRole = roleRepository.findByRoleCode("ADMIN")
                .orElseThrow(() -> new IllegalStateException(
                        "ADMIN role not found. Run the SQL Server seed script first."));

        User admin = new User(
                "admin",
                "admin@university.local",
                passwordEncoder.encode("Admin@123"),
                adminRole,
                "System Administrator"
        );
        admin.resetPassword(admin.getPasswordHash(), true);
        userRepository.save(admin);
    }
}
