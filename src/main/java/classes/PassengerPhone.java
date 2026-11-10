package classes;

public class PassengerPhone {

    private Integer passengerPhoneId;
    private Integer passengerId;
    private String phoneNumber;
    private String lineType;

    public PassengerPhone() {}

    public PassengerPhone(Integer passengerPhoneId, Integer passengerId, String phoneNumber, String lineType) {
        this.passengerPhoneId = passengerPhoneId;
        this.passengerId = passengerId;
        this.phoneNumber = phoneNumber;
        this.lineType = lineType;
    }

    public Integer getPassengerPhoneId() {
        return passengerPhoneId;
    }

    public void setPassengerPhoneId(Integer passengerPhoneId) {
        this.passengerPhoneId = passengerPhoneId;
    }

    public Integer getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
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
