package classes;

public class RouteStop {

    private Integer routeStopId;
    private Integer routeId;
    private Integer portId;
    private Integer stopOrder;

    public RouteStop() {}

    public RouteStop(Integer routeStopId, Integer routeId, Integer portId, Integer stopOrder) {
        this.routeStopId = routeStopId;
        this.routeId = routeId;
        this.portId = portId;
        this.stopOrder = stopOrder;
    }

    public Integer getRouteStopId() {
        return routeStopId;
    }

    public void setRouteStopId(Integer routeStopId) {
        this.routeStopId = routeStopId;
    }

    public Integer getRouteId() {
        return routeId;
    }

    public void setRouteId(Integer routeId) {
        this.routeId = routeId;
    }

    public Integer getPortId() {
        return portId;
    }

    public void setPortId(Integer portId) {
        this.portId = portId;
    }

    public Integer getStopOrder() {
        return stopOrder;
    }

    public void setStopOrder(Integer stopOrder) {
        this.stopOrder = stopOrder;
    }

}
