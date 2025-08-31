package com.example.citycyclerentals;

public class Cycle {
    public String id;
    public String name;
    public String type;
    public String price;

    // Default constructor required for Firebase
    public Cycle() {}

    public Cycle(String id, String name, String type, String price) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
    }
}
