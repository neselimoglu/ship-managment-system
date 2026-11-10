package classes; 

import java.math.BigDecimal;

public class CabinType {

    private Integer cabinTypeId;
    private String typeName;
    private BigDecimal basePrice;

    public CabinType() {}

    public CabinType(Integer cabinTypeId, String typeName, BigDecimal basePrice) {
        this.cabinTypeId = cabinTypeId;
        this.typeName = typeName;
        this.basePrice = basePrice;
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

}
