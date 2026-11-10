package classes;

public class EmployeePhone {

    private Integer employeePhoneId;
    private Integer employeeId;
    private String phoneNumber;
    private String lineType;

    public EmployeePhone() {}

    public EmployeePhone(Integer employeePhoneId, Integer employeeId, String phoneNumber, String lineType) {
        this.employeePhoneId = employeePhoneId;
        this.employeeId = employeeId;
        this.phoneNumber = phoneNumber;
        this.lineType = lineType;
    }

    public Integer getEmployeePhoneId() {
        return employeePhoneId;
    }

    public void setEmployeePhoneId(Integer employeePhoneId) {
        this.employeePhoneId = employeePhoneId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLineType() {
        return lineType;
    }

    public void setLineType(String lineType) {
        this.lineType = lineType;
    }

}
