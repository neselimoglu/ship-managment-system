package classes;

import java.math.BigDecimal;

public class PassengerType {

    private Integer passengerTypeId;
    private String typeName;
    private BigDecimal discountRate;

    private boolean isActive = true;

    public PassengerType() {}

    public PassengerType(Integer passengerTypeId, String typeName, BigDecimal discountRate, boolean isActive) {
        this.passengerTypeId = passengerTypeId;
        this.typeName = typeName;
        this.discountRate = discountRate;
        this.isActive = isActive;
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


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
