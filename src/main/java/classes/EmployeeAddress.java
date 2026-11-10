package classes;

public class EmployeeAddress {

    private Integer employeeAddressId;
    private Integer employeeId;
    private Integer countryId;
    private String fullAddress;
    private String postalCode;

    public EmployeeAddress() {}

    public EmployeeAddress(Integer employeeAddressId, Integer employeeId, Integer countryId, String fullAddress, String postalCode) {
        this.employeeAddressId = employeeAddressId;
        this.employeeId = employeeId;
        this.countryId = countryId;
        this.fullAddress = fullAddress;
        this.postalCode = postalCode;
    }

    public Integer getEmployeeAddressId() {
        return employeeAddressId;
    }

    public void setEmployeeAddressId(Integer employeeAddressId) {
        this.employeeAddressId = employeeAddressId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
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
