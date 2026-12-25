package myjava.university_management_system.security;

import java.util.List;
import myjava.university_management_system.model.auth.RolePermission;
import myjava.university_management_system.model.auth.User;
import myjava.university_management_system.repository.RolePermissionRepository;
import myjava.university_management_system.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final RolePermissionRepository rolePermissionRepository;

    public CustomUserDetailsService(UserRepository userRepository,
                                    RolePermissionRepository rolePermissionRepository) {
        this.userRepository = userRepository;
        this.rolePermissionRepository = rolePermissionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsernameWithRole(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        List<String> permissionCodes = rolePermissionRepository
                .findAllByRoleIdWithPermission(user.getRole().getRoleId())
                .stream()
                .map(RolePermission::toAuthorityCodes)
                .flatMap(List::stream)
                .toList();

        return new CustomUserDetails(user, permissionCodes);
    }
}
