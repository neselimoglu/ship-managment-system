package classes;

import java.math.BigDecimal;

public class TicketType {

    private Integer ticketTypeId;
    private String typeName;
    private BigDecimal priceMultiplier;

    public TicketType() {}

    public TicketType(Integer ticketTypeId, String typeName, BigDecimal priceMultiplier) {
        this.ticketTypeId = ticketTypeId;
        this.typeName = typeName;
        this.priceMultiplier = priceMultiplier;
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

}
