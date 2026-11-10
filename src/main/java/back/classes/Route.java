package classes;

public class Route {

    private Integer routeId;
    private String routeName;

    public Route() {}

    public Route(Integer routeId, String routeName) {
        this.routeId = routeId;
        this.routeName = routeName;
    }

    public Integer getRouteId() {
        return routeId;
    }

    public void setRouteId(Integer routeId) {
        this.routeId = routeId;
    }

    public String getRouteName() {
        return routeName;
    }

    public void setRouteName(String routeName) {
        this.routeName = routeName;
    }

}
