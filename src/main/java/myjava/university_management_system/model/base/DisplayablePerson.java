package myjava.university_management_system.model.base;

public interface DisplayablePerson {
    String getPersonCode();
    String getFullName();
    String getRoleLabel();

    default String getDisplayLabel() {
        return getPersonCode() + " - " + getFullName();
    }
}
