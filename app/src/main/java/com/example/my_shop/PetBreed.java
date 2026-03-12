package com.example.my_shop;

public class PetBreed {
    private String name;
    private int availability;
    private double price;

    public PetBreed(String name, int availability, double price) {
        this.name = name;
        this.availability = availability;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getAvailability() {
        return availability;
    }

    public void setAvailability(int availability) {
        this.availability = availability;
    }

    public double getPrice() {
        return price;
    }
}
