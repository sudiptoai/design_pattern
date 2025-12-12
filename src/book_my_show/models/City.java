package book_my_show.models;

import java.util.List;

public class City {
    private String cityName;
    private String cityCode;
    private List<Theatres> theatres;

    public City(String cityName, String cityCode) {
        this.cityName = cityName;
    }
    public String getCityName() {
        return cityName;
    }
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
    public String getCityCode() {
        return cityCode;
    }
    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }
    @Override
    public String toString() {
        return "cityName=" + cityName + ", cityCode=" + cityCode;
    }
}
