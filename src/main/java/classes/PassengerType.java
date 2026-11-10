package classes;

import java.math.BigDecimal;

public class PassengerType {

    private Integer passengerTypeId;
    private String typeName;
    private BigDecimal discountRate;

    public PassengerType() {}

    public PassengerType(Integer passengerTypeId, String typeName, BigDecimal discountRate) {
        this.passengerTypeId = passengerTypeId;
        this.typeName = typeName;
        this.discountRate = discountRate;
    }

    public Integer getPassengerTypeId() {
        return passengerTypeId;
    }

    public void setPassengerTypeId(Integer passengerTypeId) {
        this.passengerTypeId = passengerTypeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public BigDecimal getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(BigDecimal discountRate) {
        this.discountRate = discountRate;
    }

}
