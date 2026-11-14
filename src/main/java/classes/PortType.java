package classes;

public class PortType {

    private Integer portTypeId;
    private String typeName;

    private boolean isActive = true;

    public PortType() {}

    public PortType(Integer portTypeId, String typeName, boolean isActive) {
        this.portTypeId = portTypeId;
        this.typeName = typeName;
        this.isActive = isActive;
    }

    public Integer getPortTypeId() {
        return portTypeId;
    }

    public void setPortTypeId(Integer portTypeId) {
        this.portTypeId = portTypeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
