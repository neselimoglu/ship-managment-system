package classes;

import java.time.LocalDateTime;

public class VoyageStop {

    private Integer voyageStopId;
    private Integer voyageId;
    private Integer routeStopId;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;

    private boolean isActive = true;

    public VoyageStop() {}

    public VoyageStop(Integer voyageStopId, Integer voyageId, Integer routeStopId, LocalDateTime arrivalTime, LocalDateTime departureTime, boolean isActive) {
        this.voyageStopId = voyageStopId;
        this.voyageId = voyageId;
        this.routeStopId = routeStopId;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.isActive = isActive;
    }

    public Integer getVoyageStopId() {
        return voyageStopId;
    }

    public void setVoyageStopId(Integer voyageStopId) {
        this.voyageStopId = voyageStopId;
    }

    public Integer getVoyageId() {
        return voyageId;
    }

    public void setVoyageId(Integer voyageId) {
        this.voyageId = voyageId;
    }

    public Integer getRouteStopId() {
        return routeStopId;
    }

    public void setRouteStopId(Integer routeStopId) {
        this.routeStopId = routeStopId;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
