package book_my_show.models;

import java.util.ArrayList;
import java.util.List;

public class Theatres {
    private int id;
    private String name;
    private String address;
    private List<Screens> screens;

    public Theatres(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.screens = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Screens> getScreens() {
        return screens;
    }

    public void setScreens(List<Screens> screens) {
        this.screens = screens;
    }
}
