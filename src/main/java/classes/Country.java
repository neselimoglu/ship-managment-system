package classes;

public class Country {

    private Integer countryId;
    private Integer regionId;
    private String countryName;

    private boolean isActive = true;

    public Country() {}

    public Country(Integer countryId, Integer regionId, String countryName, boolean isActive) {
        this.countryId = countryId;
        this.regionId = regionId;
        this.countryName = countryName;
        this.isActive = isActive;
    }

    public Integer getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

    public Integer getRegionId() {
        return regionId;
    }

    public void setRegionId(Integer regionId) {
        this.regionId = regionId;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
