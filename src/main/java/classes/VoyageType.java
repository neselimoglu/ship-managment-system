package classes;

public class VoyageType {

    private Integer voyageTypeId;
    private String typeName;

    private boolean isActive = true;

    public VoyageType() {}

    public VoyageType(Integer voyageTypeId, String typeName, boolean isActive) {
        this.voyageTypeId = voyageTypeId;
        this.typeName = typeName;
        this.isActive = isActive;
    }

    public Integer getVoyageTypeId() {
        return voyageTypeId;
    }

    public void setVoyageTypeId(Integer voyageTypeId) {
        this.voyageTypeId = voyageTypeId;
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
