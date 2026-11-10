package classes;

public class ShipModel {

    private Integer shipModelId;
    private String modelName;
    private Integer productionYear;
    private Integer maxPassenger;
    private Integer maxCrew;

    public ShipModel() {}

    public ShipModel(Integer shipModelId, String modelName, Integer productionYear, Integer maxPassenger, Integer maxCrew) {
        this.shipModelId = shipModelId;
        this.modelName = modelName;
        this.productionYear = productionYear;
        this.maxPassenger = maxPassenger;
        this.maxCrew = maxCrew;
    }

    public Integer getShipModelId() {
        return shipModelId;
    }

    public void setShipModelId(Integer shipModelId) {
        this.shipModelId = shipModelId;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public Integer getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(Integer productionYear) {
        this.productionYear = productionYear;
    }

    public Integer getMaxPassenger() {
        return maxPassenger;
    }

    public void setMaxPassenger(Integer maxPassenger) {
        this.maxPassenger = maxPassenger;
    }

    public Integer getMaxCrew() {
        return maxCrew;
    }

    public void setMaxCrew(Integer maxCrew) {
        this.maxCrew = maxCrew;
    }

}
