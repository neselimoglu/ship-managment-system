package classes;

public class Passenger {

    private int personId;
    private int passengerTypeId;

    private boolean isActive = true;

    public Passenger() {
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int v) {
        this.personId = v;
    }

    public int getPassengerTypeId() {
        return passengerTypeId;
    }

    public void setPassengerTypeId(int v) {
        this.passengerTypeId = v;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
