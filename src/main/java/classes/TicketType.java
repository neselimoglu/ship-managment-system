package classes;

import java.math.BigDecimal;

public class TicketType {

    private Integer ticketTypeId;
    private String typeName;
    private BigDecimal priceMultiplier;
    private int baggageAllowanceKg;

    private boolean isActive = true;

    public TicketType() {}

    public TicketType(Integer ticketTypeId, String typeName, BigDecimal priceMultiplier, int baggageAllowanceKg, boolean isActive) {
        this.ticketTypeId = ticketTypeId;
        this.typeName = typeName;
        this.priceMultiplier = priceMultiplier;
        this.baggageAllowanceKg = baggageAllowanceKg;
        this.isActive = isActive;
    }

    public Integer getTicketTypeId() {
        return ticketTypeId;
    }

    public void setTicketTypeId(Integer ticketTypeId) {
        this.ticketTypeId = ticketTypeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public BigDecimal getPriceMultiplier() {
        return priceMultiplier;
    }

    public void setPriceMultiplier(BigDecimal priceMultiplier) {
        this.priceMultiplier = priceMultiplier;
    }

    public int getBaggageAllowanceKg() {
        return baggageAllowanceKg;
    }

    public void setBaggageAllowanceKg(int baggageAllowanceKg) {
        this.baggageAllowanceKg = baggageAllowanceKg;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
