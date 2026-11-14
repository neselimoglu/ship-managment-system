package classes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Ticket {

    private Integer ticketId;
    private Integer voyageId;
    private Integer passengerId;
    private Integer cabinId;
    private Integer ticketTypeId;
    private Integer agencyId;
    private String pnrCode;
    private LocalDateTime saleDate;
    private BigDecimal ticketPrice;
    private String status;

    private boolean isActive = true;

    public Ticket() {}

    public Ticket(Integer ticketId, Integer voyageId, Integer passengerId, Integer cabinId, Integer ticketTypeId, Integer agencyId, String pnrCode, LocalDateTime saleDate, BigDecimal ticketPrice, String status, boolean isActive) {
        this.ticketId = ticketId;
        this.voyageId = voyageId;
        this.passengerId = passengerId;
        this.cabinId = cabinId;
        this.ticketTypeId = ticketTypeId;
        this.agencyId = agencyId;
        this.pnrCode = pnrCode;
        this.saleDate = saleDate;
        this.ticketPrice = ticketPrice;
        this.status = status;
        this.isActive = isActive;
    }

    public Integer getTicketId() {
        return ticketId;
    }

    public void setTicketId(Integer ticketId) {
        this.ticketId = ticketId;
    }

    public Integer getVoyageId() {
        return voyageId;
    }

    public void setVoyageId(Integer voyageId) {
        this.voyageId = voyageId;
    }

    public Integer getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(Integer passengerId) {
        this.passengerId = passengerId;
    }

    public Integer getCabinId() {
        return cabinId;
    }

    public void setCabinId(Integer cabinId) {
        this.cabinId = cabinId;
    }

    public Integer getTicketTypeId() {
        return ticketTypeId;
    }

    public void setTicketTypeId(Integer ticketTypeId) {
        this.ticketTypeId = ticketTypeId;
    }

    public Integer getAgencyId() {
        return agencyId;
    }

    public void setAgencyId(Integer agencyId) {
        this.agencyId = agencyId;
    }

    public String getPnrCode() {
        return pnrCode;
    }

    public void setPnrCode(String pnrCode) {
        this.pnrCode = pnrCode;
    }

    public LocalDateTime getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDateTime saleDate) {
        this.saleDate = saleDate;
    }

    public BigDecimal getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(BigDecimal ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
