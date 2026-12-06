package kz.atu.lab14;

public class Smartphone {
    private String model;
    private String brand;
    private String storage;
    private String color;
    private double priceKzt;

    public Smartphone(String model, String brand, String storage, String color, double priceKzt) {
        this.model = model;
        this.brand = brand;
        this.storage = storage;
        this.color = color;
        this.priceKzt = priceKzt;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getStorage() {
        return storage;
    }

    public void setStorage(String storage) {
        this.storage = storage;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPriceKzt() {
        return priceKzt;
    }

    public void setPriceKzt(double priceKzt) {
        this.priceKzt = priceKzt;
    }
}