package classes;

import java.time.LocalDate;

public class Passenger {

    private Integer passengerId;
    private Integer passengerTypeId;
    private Integer nationalityId;
    private String nationalId;
    private String passportNumber;
    private String firstName;
    private String lastName;
    private String gender;
    private LocalDate birthDate;

    public Passenger() {}

    public Passenger(Integer passengerId, Integer passengerTypeId, Integer nationalityId, String nationalId, String passportNumber, String firstName, String lastName, String gender, LocalDate birthDate) {
        this.passengerId = passengerId;
        this.passengerTypeId = passengerTypeId;
        this.nationalityId = nationalityId;
        this.nationalId = nationalId;
        this.passportNumber = passportNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.birthDate = birthDate;
    }

    public Integer getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
    }

    public Integer getPassengerTypeId() {
        return passengerTypeId;
    }

    public void setPassengerTypeId(Integer passengerTypeId) {
        this.passengerTypeId = passengerTypeId;
    }

    public Integer getNationalityId() {
        return nationalityId;
    }

    public void setNationalityId(Integer nationalityId) {
        this.nationalityId = nationalityId;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

}
