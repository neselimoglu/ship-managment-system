package classes;

public class Port {

    private Integer portId;
    private Integer countryId;
    private Integer portTypeId;
    private String portName;
    private Integer cityId;
    private Integer capacity;

    private boolean isActive = true;

    public Port() {}

    public Port(Integer portId, Integer countryId, Integer portTypeId, String portName, Integer capacity, boolean isActive) {
        this(portId, countryId, portTypeId, portName, null, capacity, isActive);
    }

    public Port(Integer portId, Integer countryId, Integer portTypeId, String portName, Integer cityId, Integer capacity, boolean isActive) {
        this.portId = portId;
        this.countryId = countryId;
        this.portTypeId = portTypeId;
        this.portName = portName;
        this.cityId = cityId;
        this.capacity = capacity;
        this.isActive = isActive;
    }

    public Integer getPortId() {
        return portId;
    }

    public void setPortId(Integer portId) {
        this.portId = portId;
    }

    public Integer getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

    public Integer getPortTypeId() {
        return portTypeId;
    }

    public void setPortTypeId(Integer portTypeId) {
        this.portTypeId = portTypeId;
    }

    public String getPortName() {
        return portName;
    }

    public void setPortName(String portName) {
        this.portName = portName;
    }

    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
