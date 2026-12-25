package myjava.university_management_system.dto.setting;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import myjava.university_management_system.enums.CurrencyCode;

public final class SettingDtos {

    private SettingDtos() {
    }

    public static class UniversitySettingForm {

        @NotBlank(message = "University name is required.")
        @Size(max = 200, message = "University name must not exceed 200 characters.")
        private String universityName;

        @Size(max = 50, message = "Short name must not exceed 50 characters.")
        private String universityShortName;

        @Size(max = 300, message = "Logo path must not exceed 300 characters.")
        private String logoPath;

        @Size(max = 50, message = "Phone must not exceed 50 characters.")
        private String phone;

        @Email(message = "Please enter a valid email address.")
        @Size(max = 150, message = "Email must not exceed 150 characters.")
        private String email;

        @Size(max = 200, message = "Website must not exceed 200 characters.")
        private String website;

        @Size(max = 350, message = "Address must not exceed 350 characters.")
        private String address;

        private Long currentAcademicYearId;
        private Long currentSemesterId;

        @NotNull(message = "Default currency is required.")
        private CurrencyCode defaultCurrency = CurrencyCode.USD;

        @NotNull(message = "USD to KHR rate is required.")
        @DecimalMin(value = "100.00", message = "Exchange rate must be at least 100.00.")
        @DecimalMax(value = "50000.00", message = "Exchange rate must not exceed 50000.00.")
        @Digits(integer = 10, fraction = 2, message = "Exchange rate allows up to 2 decimal places.")
        private BigDecimal usdToKhrRate = new BigDecimal("4100.00");

        @NotNull(message = "Default tuition due days is required.")
        @Min(value = 1, message = "Due days must be at least 1.")
        @Max(value = 365, message = "Due days must not exceed 365.")
        private Integer defaultTuitionDueDays = 30;

        @NotNull(message = "Late penalty percent is required.")
        @DecimalMin(value = "0.00", message = "Late penalty percent cannot be negative.")
        @DecimalMax(value = "100.00", message = "Late penalty percent cannot exceed 100.00.")
        @Digits(integer = 3, fraction = 2, message = "Late penalty percent allows up to 2 decimal places.")
        private BigDecimal latePenaltyPercent = new BigDecimal("0.00");

        @NotNull(message = "Standard working days is required.")
        @DecimalMin(value = "1.00", message = "Standard working days must be at least 1.00.")
        @DecimalMax(value = "31.00", message = "Standard working days must not exceed 31.00.")
        @Digits(integer = 3, fraction = 2, message = "Standard working days allows up to 2 decimal places.")
        private BigDecimal standardWorkingDays = new BigDecimal("26.00");

        @NotNull(message = "Standard hours per day is required.")
        @DecimalMin(value = "0.50", message = "Standard hours per day must be at least 0.50.")
        @DecimalMax(value = "24.00", message = "Standard hours per day must not exceed 24.00.")
        @Digits(integer = 3, fraction = 2, message = "Standard hours per day allows up to 2 decimal places.")
        private BigDecimal standardHoursPerDay = new BigDecimal("8.00");

        @NotNull(message = "OT rate multiplier is required.")
        @DecimalMin(value = "1.00", message = "OT rate multiplier must be at least 1.00.")
        @DecimalMax(value = "10.00", message = "OT rate multiplier must not exceed 10.00.")
        @Digits(integer = 3, fraction = 2, message = "OT rate multiplier allows up to 2 decimal places.")
        private BigDecimal otRateMultiplier = new BigDecimal("1.50");

        @NotNull(message = "Late-to-absent ratio is required.")
        @Min(value = 1, message = "Late-to-absent ratio must be at least 1.")
        @Max(value = 100, message = "Late-to-absent ratio must not exceed 100.")
        private Integer lateToAbsentRatio = 3;

        private boolean excusedCountsInAttendance;

        @NotBlank(message = "GPA retake policy is required.")
        @Size(max = 10, message = "GPA retake policy must not exceed 10 characters.")
        private String gpaRetakePolicy = "HIGHEST";

        public String getUniversityName() {
            return universityName;
        }

        public void setUniversityName(String universityName) {
            this.universityName = universityName;
        }

        public String getUniversityShortName() {
            return universityShortName;
        }

        public void setUniversityShortName(String universityShortName) {
            this.universityShortName = universityShortName;
        }

        public String getLogoPath() {
            return logoPath;
        }

        public void setLogoPath(String logoPath) {
            this.logoPath = logoPath;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getWebsite() {
            return website;
        }

        public void setWebsite(String website) {
            this.website = website;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public Long getCurrentAcademicYearId() {
            return currentAcademicYearId;
        }

        public void setCurrentAcademicYearId(Long currentAcademicYearId) {
            this.currentAcademicYearId = currentAcademicYearId;
        }

        public Long getCurrentSemesterId() {
            return currentSemesterId;
        }

        public void setCurrentSemesterId(Long currentSemesterId) {
            this.currentSemesterId = currentSemesterId;
        }

        public CurrencyCode getDefaultCurrency() {
            return defaultCurrency;
        }

        public void setDefaultCurrency(CurrencyCode defaultCurrency) {
            this.defaultCurrency = defaultCurrency;
        }

        public BigDecimal getUsdToKhrRate() {
            return usdToKhrRate;
        }

        public void setUsdToKhrRate(BigDecimal usdToKhrRate) {
            this.usdToKhrRate = usdToKhrRate;
        }

        public Integer getDefaultTuitionDueDays() {
            return defaultTuitionDueDays;
        }

        public void setDefaultTuitionDueDays(Integer defaultTuitionDueDays) {
            this.defaultTuitionDueDays = defaultTuitionDueDays;
        }

        public BigDecimal getLatePenaltyPercent() {
            return latePenaltyPercent;
        }

        public void setLatePenaltyPercent(BigDecimal latePenaltyPercent) {
            this.latePenaltyPercent = latePenaltyPercent;
        }

        public BigDecimal getStandardWorkingDays() {
            return standardWorkingDays;
        }

        public void setStandardWorkingDays(BigDecimal standardWorkingDays) {
            this.standardWorkingDays = standardWorkingDays;
        }

        public BigDecimal getStandardHoursPerDay() {
            return standardHoursPerDay;
        }

        public void setStandardHoursPerDay(BigDecimal standardHoursPerDay) {
            this.standardHoursPerDay = standardHoursPerDay;
        }

        public BigDecimal getOtRateMultiplier() {
            return otRateMultiplier;
        }

        public void setOtRateMultiplier(BigDecimal otRateMultiplier) {
            this.otRateMultiplier = otRateMultiplier;
        }

        public Integer getLateToAbsentRatio() {
            return lateToAbsentRatio;
        }

        public void setLateToAbsentRatio(Integer lateToAbsentRatio) {
            this.lateToAbsentRatio = lateToAbsentRatio;
        }

        public boolean isExcusedCountsInAttendance() {
            return excusedCountsInAttendance;
        }

        public void setExcusedCountsInAttendance(boolean excusedCountsInAttendance) {
            this.excusedCountsInAttendance = excusedCountsInAttendance;
        }

        public String getGpaRetakePolicy() {
            return gpaRetakePolicy;
        }

        public void setGpaRetakePolicy(String gpaRetakePolicy) {
            this.gpaRetakePolicy = gpaRetakePolicy;
        }
    }
}
