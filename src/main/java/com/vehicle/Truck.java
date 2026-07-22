package com.vehicle;

public class Truck extends Vehicle{
    private double cargoCapacity;

    public Truck (String vehicleId, String model, String manufacturer,
                  int year, double dailyRentalRate, boolean isAvailable, double cargoCapacity){
        super(vehicleId, model, manufacturer, year, dailyRentalRate, isAvailable);
        this.cargoCapacity = cargoCapacity;
    }

    @Override
    public double calculateRentalCost(int days){
        return this.dailyRentalRate + cargoCapacity;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "cargoCapacity=" + cargoCapacity +
                '}';
    }
}
