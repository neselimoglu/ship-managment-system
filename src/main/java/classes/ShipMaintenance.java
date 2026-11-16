package classes;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ShipMaintenance {

    private Integer shipMaintenanceId;
    private Integer shipId;
    private LocalDate maintenanceDate;
    private String description;
    private BigDecimal cost;

    private boolean isActive = true;

    public ShipMaintenance() {}

    public ShipMaintenance(Integer shipMaintenanceId, Integer shipId, LocalDate maintenanceDate, String description, BigDecimal cost, boolean isActive) {
        this.shipMaintenanceId = shipMaintenanceId;
        this.shipId = shipId;
        this.maintenanceDate = maintenanceDate;
        this.description = description;
        this.cost = cost;
        this.isActive = isActive;
    }

    public Integer getShipMaintenanceId() {
        return shipMaintenanceId;
    }

    public void setShipMaintenanceId(Integer shipMaintenanceId) {
        this.shipMaintenanceId = shipMaintenanceId;
    }

    public Integer getShipId() {
        return shipId;
    }

    public void setShipId(Integer shipId) {
        this.shipId = shipId;
    }

    public LocalDate getMaintenanceDate() {
        return maintenanceDate;
    }

    public void setMaintenanceDate(LocalDate maintenanceDate) {
        this.maintenanceDate = maintenanceDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
