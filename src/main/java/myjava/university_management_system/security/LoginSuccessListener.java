package myjava.university_management_system.security;

import myjava.university_management_system.repository.UserRepository;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class LoginSuccessListener {

    private final UserRepository userRepository;

    public LoginSuccessListener(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @EventListener
    @Transactional
    public void onAuthenticationSuccess(AuthenticationSuccessEvent event) {
        Object principal = event.getAuthentication().getPrincipal();
        if (principal instanceof CustomUserDetails userDetails) {
            userRepository.findByUsernameWithRole(userDetails.getUsername())
                    .ifPresent(user -> {
                        user.recordLogin();
                        userRepository.save(user);
                    });
        }
    }
}
