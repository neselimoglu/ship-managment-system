package classes;
import java.math.BigDecimal;

public class Baggage {

    private Integer baggageId;
    private Integer ticketId;
    private BigDecimal weightKg;
    private Boolean isDelivered;

    private boolean isActive = true;

    public Baggage() {}

    public Baggage(Integer baggageId, Integer ticketId, BigDecimal weightKg, Boolean isDelivered, boolean isActive) {
        this.baggageId = baggageId;
        this.ticketId = ticketId;
        this.weightKg = weightKg;
        this.isDelivered = isDelivered;
        this.isActive = isActive;
    }

    public Integer getBaggageId() {
        return baggageId;
    }

    public void setBaggageId(Integer baggageId) {
        this.baggageId = baggageId;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public BigDecimal getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(BigDecimal weightKg) {
        this.weightKg = weightKg;
    }

    public Boolean getIsDelivered() {
        return isDelivered;
    }

    public void setIsDelivered(Boolean isDelivered) {
        this.isDelivered = isDelivered;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
