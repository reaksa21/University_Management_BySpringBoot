package myjava.university_management_system.model.setting;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import myjava.university_management_system.enums.CurrencyCode;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Nationalized;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "university_settings", schema = "dbo")
public class UniversitySetting {

    @Id
    @Column(name = "setting_id", nullable = false)
    private Integer settingId = 1;

    @Nationalized
    @Column(name = "university_name", nullable = false, length = 200)
    private String universityName;

    @Nationalized
    @Column(name = "university_short_name", length = 50)
    private String universityShortName;

    @Nationalized
    @Column(name = "logo_path", length = 300)
    private String logoPath;

    @Nationalized
    @Column(name = "phone", length = 50)
    private String phone;

    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "email", length = 150)
    private String email;

    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "website", length = 200)
    private String website;

    @Nationalized
    @Column(name = "address", length = 350)
    private String address;

    @Column(name = "current_academic_year_id")
    private Long currentAcademicYearId;

    @Column(name = "current_semester_id")
    private Long currentSemesterId;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "default_currency", nullable = false, length = 3)
    private CurrencyCode defaultCurrency = CurrencyCode.USD;

    @Column(name = "usd_to_khr_rate", nullable = false, precision = 12, scale = 2)
    private BigDecimal usdToKhrRate = new BigDecimal("4100.00");

    @Column(name = "default_tuition_due_days", nullable = false)
    private Integer defaultTuitionDueDays = 30;

    @Column(name = "late_penalty_percent", nullable = false, precision = 5, scale = 2)
    private BigDecimal latePenaltyPercent = new BigDecimal("0.00");

    @Column(name = "standard_working_days", nullable = false, precision = 5, scale = 2)
    private BigDecimal standardWorkingDays = new BigDecimal("26.00");

    @Column(name = "standard_hours_per_day", nullable = false, precision = 5, scale = 2)
    private BigDecimal standardHoursPerDay = new BigDecimal("8.00");

    @Column(name = "ot_rate_multiplier", nullable = false, precision = 5, scale = 2)
    private BigDecimal otRateMultiplier = new BigDecimal("1.50");

    @Column(name = "late_to_absent_ratio", nullable = false)
    private Integer lateToAbsentRatio = 3;

    @Column(name = "excused_counts_in_attendance", nullable = false)
    private Boolean excusedCountsInAttendance = Boolean.FALSE;

    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "gpa_retake_policy", nullable = false, length = 10)
    private String gpaRetakePolicy = "HIGHEST";

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "updated_by")
    private Long updatedBy;

    protected UniversitySetting() {
    }

    public static UniversitySetting createDefault() {
        UniversitySetting s = new UniversitySetting();
        s.settingId = 1;
        s.universityName = "ABC University";
        s.universityShortName = "ABC";
        s.defaultCurrency = CurrencyCode.USD;
        s.usdToKhrRate = new BigDecimal("4100.00");
        s.defaultTuitionDueDays = 30;
        s.latePenaltyPercent = new BigDecimal("0.00");
        s.standardWorkingDays = new BigDecimal("26.00");
        s.standardHoursPerDay = new BigDecimal("8.00");
        s.otRateMultiplier = new BigDecimal("1.50");
        s.lateToAbsentRatio = 3;
        s.excusedCountsInAttendance = Boolean.FALSE;
        s.gpaRetakePolicy = "HIGHEST";
        s.updatedAt = LocalDateTime.now(ZoneOffset.UTC).truncatedTo(ChronoUnit.SECONDS);
        return s;
    }

    public Integer getSettingId() {
        return settingId;
    }

    public void setSettingId(Integer settingId) {
        this.settingId = settingId;
    }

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

    public Boolean getExcusedCountsInAttendance() {
        return excusedCountsInAttendance;
    }

    public void setExcusedCountsInAttendance(Boolean excusedCountsInAttendance) {
        this.excusedCountsInAttendance = excusedCountsInAttendance;
    }

    public String getGpaRetakePolicy() {
        return gpaRetakePolicy;
    }

    public void setGpaRetakePolicy(String gpaRetakePolicy) {
        this.gpaRetakePolicy = gpaRetakePolicy;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }
}
