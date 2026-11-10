package classes;

public class VoyageType {

    private Integer voyageTypeId;
    private String typeName;

    public VoyageType() {}

    public VoyageType(Integer voyageTypeId, String typeName) {
        this.voyageTypeId = voyageTypeId;
        this.typeName = typeName;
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

}
