package classes;

public class PortType {

    private Integer portTypeId;
    private String typeName;

    public PortType() {}

    public PortType(Integer portTypeId, String typeName) {
        this.portTypeId = portTypeId;
        this.typeName = typeName;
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

}
