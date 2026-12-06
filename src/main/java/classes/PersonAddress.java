package classes;

public class PersonAddress {

    private int personAddressId;
    private int personId;
    private int countryId;
    private String fullAddress;
    private String postalCode;

    private boolean isActive = true;

    public PersonAddress() {
    }

    public int getPersonAddressId() {
        return personAddressId;
    }

    public void setPersonAddressId(int v) {
        this.personAddressId = v;
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int v) {
        this.personId = v;
    }

    public int getCountryId() {
        return countryId;
    }

    public void setCountryId(int v) {
        this.countryId = v;
    }

    public String getFullAddress() {
        return fullAddress;
    }

    public void setFullAddress(String v) {
        this.fullAddress = v;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String v) {
        this.postalCode = v;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
