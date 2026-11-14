package classes;

public class Cabin {

    private Integer cabinId;
    private Integer shipId;
    private Integer cabinTypeId;
    private String doorNumber;
    private Integer floor;
    private Integer bedCount;

    private boolean isActive = true;

    public Cabin() {}

    public Cabin(Integer cabinId, Integer shipId, Integer cabinTypeId, String doorNumber, Integer floor, Integer bedCount, boolean isActive) {
        this.cabinId = cabinId;
        this.shipId = shipId;
        this.cabinTypeId = cabinTypeId;
        this.doorNumber = doorNumber;
        this.floor = floor;
        this.bedCount = bedCount;
        this.isActive = isActive;
    }

    public Integer getCabinId() {
        return cabinId;
    }

    public void setCabinId(Integer cabinId) {
        this.cabinId = cabinId;
    }

    public Integer getShipId() {
        return shipId;
    }

    public void setShipId(Integer shipId) {
        this.shipId = shipId;
    }

    public Integer getCabinTypeId() {
        return cabinTypeId;
    }

    public void setCabinTypeId(Integer cabinTypeId) {
        this.cabinTypeId = cabinTypeId;
    }

    public String getDoorNumber() {
        return doorNumber;
    }

    public void setDoorNumber(String doorNumber) {
        this.doorNumber = doorNumber;
    }

    public Integer getFloor() {
        return floor;
    }

    public void setFloor(Integer floor) {
        this.floor = floor;
    }

    public Integer getBedCount() {
        return bedCount;
    }

    public void setBedCount(Integer bedCount) {
        this.bedCount = bedCount;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
