package myjava.university_management_system.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public final class UserDtos {

    private UserDtos() {}

    public record UserRow(
        Long userId,
        String username,
        String fullName,
        String email,
        Long roleId,
        String roleCode,
        String roleName,
        boolean active,
        boolean mustChangePassword,
        LocalDateTime lastLoginAt
    ) {}

    public static class UserCreateForm {
        @NotBlank(message = "Username is required.")
        @Size(min = 3, max = 60, message = "Username must be 3 to 60 characters.")
        @Pattern(regexp = "^[a-zA-Z0-9._-]+$", message = "Use only letters, numbers, dots, underscores, or hyphens.")
        private String username;

        @NotBlank(message = "Full name is required.")
        @Size(max = 150)
        private String fullName;

        @Email(message = "Enter a valid email address.")
        @Size(max = 150)
        private String email;

        @NotNull(message = "Role is required.")
        private Long roleId;

        @NotBlank(message = "Password is required.")
        @Size(min = 6, max = 72, message = "Password must be 6 to 72 characters.")
        private String password;

        @NotBlank(message = "Confirm password is required.")
        private String confirmPassword;

        private boolean active = true;
        private boolean mustChangePassword = false;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public Long getRoleId() { return roleId; }
        public void setRoleId(Long roleId) { this.roleId = roleId; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getConfirmPassword() { return confirmPassword; }
        public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
        public boolean isActive() { return active; }
        public void setActive(boolean active) { this.active = active; }
        public boolean isMustChangePassword() { return mustChangePassword; }
        public void setMustChangePassword(boolean mustChangePassword) { this.mustChangePassword = mustChangePassword; }
    }

    public static class UserEditForm {
        private String username;

        @NotBlank(message = "Full name is required.")
        @Size(max = 150)
        private String fullName;

        @Email(message = "Enter a valid email address.")
        @Size(max = 150)
        private String email;

        @NotNull(message = "Role is required.")
        private Long roleId;

        private boolean active = true;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public Long getRoleId() { return roleId; }
        public void setRoleId(Long roleId) { this.roleId = roleId; }
        public boolean isActive() { return active; }
        public void setActive(boolean active) { this.active = active; }
    }

    public static class PasswordResetForm {
        @NotBlank(message = "New password is required.")
        @Size(min = 6, max = 72, message = "Password must be 6 to 72 characters.")
        private String newPassword;

        @NotBlank(message = "Confirm password is required.")
        private String confirmPassword;

        private boolean mustChangePassword = false;

        public String getNewPassword() { return newPassword; }
        public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
        public String getConfirmPassword() { return confirmPassword; }
        public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }
        public boolean isMustChangePassword() { return mustChangePassword; }
        public void setMustChangePassword(boolean mustChangePassword) { this.mustChangePassword = mustChangePassword; }
    }
}
