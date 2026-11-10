package classes;

public class PassengerAddress {

    private Integer passengerAddressId;
    private Integer passengerId;
    private Integer countryId;
    private String fullAddress;
    private String postalCode;

    public PassengerAddress() {}

    public PassengerAddress(Integer passengerAddressId, Integer passengerId, Integer countryId, String fullAddress, String postalCode) {
        this.passengerAddressId = passengerAddressId;
        this.passengerId = passengerId;
        this.countryId = countryId;
        this.fullAddress = fullAddress;
        this.postalCode = postalCode;
    }

    public Integer getPassengerAddressId() {
        return passengerAddressId;
    }

    public void setPassengerAddressId(Integer passengerAddressId) {
        this.passengerAddressId = passengerAddressId;
    }

    public Integer getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
    }

    public Integer getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

    public String getFullAddress() {
        return fullAddress;
    }

    public void setFullAddress(String fullAddress) {
        this.fullAddress = fullAddress;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

}
