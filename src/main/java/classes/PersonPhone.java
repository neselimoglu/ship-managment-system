package classes;

public class PersonPhone {

    private int personPhoneId;
    private int personId;
    private String phoneNumber;
    private String lineType;

    public PersonPhone() {
    }

    public int getPersonPhoneId() {
        return personPhoneId;
    }

    public void setPersonPhoneId(int v) {
        this.personPhoneId = v;
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int v) {
        this.personId = v;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String v) {
        this.phoneNumber = v;
    }

    public String getLineType() {
        return lineType;
    }

    public void setLineType(String v) {
        this.lineType = v;
    }
}
