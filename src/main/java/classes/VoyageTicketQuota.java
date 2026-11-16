package classes;

public class VoyageTicketQuota {

    private int voyageTicketQuotaId;
    private int voyageId;
    private int ticketTypeId;
    private int maxQuantity;
    private boolean isActive = true;

    public VoyageTicketQuota() {
    }

    public int getVoyageTicketQuotaId() {
        return voyageTicketQuotaId;
    }

    public void setVoyageTicketQuotaId(int voyageTicketQuotaId) {
        this.voyageTicketQuotaId = voyageTicketQuotaId;
    }

    public int getVoyageId() {
        return voyageId;
    }

    public void setVoyageId(int voyageId) {
        this.voyageId = voyageId;
    }

    public int getTicketTypeId() {
        return ticketTypeId;
    }

    public void setTicketTypeId(int ticketTypeId) {
        this.ticketTypeId = ticketTypeId;
    }

    public int getMaxQuantity() {
        return maxQuantity;
    }

    public void setMaxQuantity(int maxQuantity) {
        this.maxQuantity = maxQuantity;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }
}