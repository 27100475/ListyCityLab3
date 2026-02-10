package com.example.listycitylab3;

import java.io.Serializable;

// Implementing Serializable allows the object to be passed into a Bundle
public class City implements Serializable {
    private String name;
    private String province;

    public City(String name, String province) {
        this.name = name;
        this.province = province;
    }

    public String getName() { return name; }
    public String getProvince() { return province; }

    // Added Setters for Participation Exercise
    public void setName(String name) { this.name = name; }
    public void setProvince(String province) { this.province = province; }
}