package kz.atu.lab12.model;

public record Smartphone(
        int id, String brand, String model, double price,
        String cpu, String ram, String camera, String battery, String display
) {}