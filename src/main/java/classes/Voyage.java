package classes;
import java.time.LocalDateTime;

public class Voyage {

    private Integer voyageId;
    private Integer voyageTypeId;
    private Integer routeId;
    private Integer shipId;
    private LocalDateTime departureTime;
    private LocalDateTime estimatedArrival;
    private String status;

    private boolean isActive = true;

    public Voyage() {}

    public Voyage(Integer voyageId, Integer voyageTypeId, Integer routeId, Integer shipId, LocalDateTime departureTime, LocalDateTime estimatedArrival, String status, boolean isActive) {
        this.voyageId = voyageId;
        this.voyageTypeId = voyageTypeId;
        this.routeId = routeId;
        this.shipId = shipId;
        this.departureTime = departureTime;
        this.estimatedArrival = estimatedArrival;
        this.status = status;
        this.isActive = isActive;
    }

    public Integer getVoyageId() {
        return voyageId;
    }

    public void setVoyageId(Integer voyageId) {
        this.voyageId = voyageId;
    }

    public Integer getVoyageTypeId() {
        return voyageTypeId;
    }

    public void setVoyageTypeId(Integer voyageTypeId) {
        this.voyageTypeId = voyageTypeId;
    }

    public Integer getRouteId() {
        return routeId;
    }

    public void setRouteId(Integer routeId) {
        this.routeId = routeId;
    }

    public Integer getShipId() {
        return shipId;
    }

    public void setShipId(Integer shipId) {
        this.shipId = shipId;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getEstimatedArrival() {
        return estimatedArrival;
    }

    public void setEstimatedArrival(LocalDateTime estimatedArrival) {
        this.estimatedArrival = estimatedArrival;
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
