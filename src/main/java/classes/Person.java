package classes;

public class Person {

    private int personId;
    private int nationalityId;
    private String nationalId;
    private String passportNumber;
    private String firstName;
    private String lastName;
    private String gender;
    private java.sql.Date birthDate;
    private String email;
    private String password;

    private boolean isActive = true;

    public Person() {
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int v) {
        this.personId = v;
    }

    public int getNationalityId() {
        return nationalityId;
    }

    public void setNationalityId(int v) {
        this.nationalityId = v;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String v) {
        this.nationalId = (v == null || v.trim().isEmpty()) ? null : v.trim();
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setPassportNumber(String v) {
        this.passportNumber = (v == null || v.trim().isEmpty()) ? null : v.trim();
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String v) {
        this.firstName = v;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String v) {
        this.lastName = v;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String v) {
        this.gender = v;
    }

    public java.sql.Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(java.sql.Date v) {
        this.birthDate = v;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String v) {
        this.email = v;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String v) {
        this.password = v;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
