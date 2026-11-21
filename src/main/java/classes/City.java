package classes;

public class City {

    private Integer cityId;
    private Integer countryId;
    private String cityName;

    private boolean isActive = true;

    public City() {}

    public City(Integer cityId, Integer countryId, String cityName, boolean isActive) {
        this.cityId = cityId;
        this.countryId = countryId;
        this.cityName = cityName;
        this.isActive = isActive;
    }

    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }

    public Integer getCountryId() {
        return countryId;
    }

    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

}
