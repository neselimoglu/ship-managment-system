package classes;

public class Ship {

    private Integer shipId;
    private Integer shipModelId;
    private String shipName;
    private String registryNumber;
    private boolean isActive = true;

    public Ship() {}

    public Ship(Integer shipId, Integer shipModelId, String shipName, String registryNumber, boolean isActive) {
        this.shipId = shipId;
        this.shipModelId = shipModelId;
        this.shipName = shipName;
        this.registryNumber = registryNumber;
        this.isActive = isActive;
    }

    public Integer getShipId() {
        return shipId;
    }

    public void setShipId(Integer shipId) {
        this.shipId = shipId;
    }

    public Integer getShipModelId() {
        return shipModelId;
    }

    public void setShipModelId(Integer shipModelId) {
        this.shipModelId = shipModelId;
    }

    public String getShipName() {
        return shipName;
    }

    public void setShipName(String shipName) {
        this.shipName = shipName;
    }

    public String getRegistryNumber() {
        return registryNumber;
    }

    public void setRegistryNumber(String registryNumber) {
        this.registryNumber = registryNumber;
    }

    public boolean isActive() {
        return isActive;
    }

    public boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
