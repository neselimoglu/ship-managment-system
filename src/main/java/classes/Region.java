package classes;

public class Region {

    private Integer regionId;
    private String regionName;

    private boolean isActive = true;

    public Region() {}

    public Region(Integer regionId, String regionName, boolean isActive) {
        this.regionId = regionId;
        this.regionName = regionName;
        this.isActive = isActive;
    }

    public Integer getRegionId() {
        return regionId;
    }

    public void setRegionId(Integer regionId) {
        this.regionId = regionId;
    }

    public String getRegionName() {
        return regionName;
    }

    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
