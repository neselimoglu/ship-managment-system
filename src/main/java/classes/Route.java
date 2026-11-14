package classes;

public class Route {

    private Integer routeId;
    private String routeName;

    private boolean isActive = true;

    public Route() {}

    public Route(Integer routeId, String routeName, boolean isActive) {
        this.routeId = routeId;
        this.routeName = routeName;
        this.isActive = isActive;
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


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
