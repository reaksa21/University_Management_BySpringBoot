package myjava.university_management_system.security;

import java.util.Collection;
import java.util.List;
import myjava.university_management_system.model.auth.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class CustomUserDetails implements UserDetails {

    private final Long userId;
    private final String username;
    private final String passwordHash;
    private final String fullName;
    private final String roleCode;
    private final boolean active;
    private final boolean mustChangePassword;
    private final List<GrantedAuthority> authorities;

    public CustomUserDetails(User user, List<String> permissionCodes) {
        this.userId = user.getUserId();
        this.username = user.getUsername();
        this.passwordHash = user.getPasswordHash();
        this.fullName = user.getFullName();
        this.roleCode = user.getRole().getRoleCode();
        this.active = user.isActive();
        this.mustChangePassword = user.isMustChangePassword();

        List<GrantedAuthority> granted = permissionCodes.stream()
                .map(code -> (GrantedAuthority) new SimpleGrantedAuthority(code))
                .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new));
        granted.add(new SimpleGrantedAuthority("ROLE_" + this.roleCode));
        this.authorities = List.copyOf(granted);
    }

    public Long getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getRoleCode() { return roleCode; }
    public boolean isMustChangePassword() { return mustChangePassword; }

    @Override public Collection<? extends GrantedAuthority> getAuthorities() { return authorities; }
    @Override public String getPassword() { return passwordHash; }
    @Override public String getUsername() { return username; }
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return active; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return active; }
}
