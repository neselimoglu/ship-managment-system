package classes; 

import java.math.BigDecimal;

public class CabinType {

    private Integer cabinTypeId;
    private String typeName;
    private BigDecimal basePrice;

    private boolean isActive = true;

    public CabinType() {}

    public CabinType(Integer cabinTypeId, String typeName, BigDecimal basePrice, boolean isActive) {
        this.cabinTypeId = cabinTypeId;
        this.typeName = typeName;
        this.basePrice = basePrice;
        this.isActive = isActive;
    }

    public Integer getCabinTypeId() {
        return cabinTypeId;
    }

    public void setCabinTypeId(Integer cabinTypeId) {
        this.cabinTypeId = cabinTypeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
