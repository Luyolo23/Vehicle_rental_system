package com.vehicle;

public class Car extends Vehicle{

    private int numberOfSeats;
    private String fuelType;

    public Car(String vehicleId, String model, String manufacturer,
               int year, double dailyRentalRate, boolean isAvailable, int numberOfSeats, String fuelType){
        super(vehicleId, model, manufacturer, year, dailyRentalRate, isAvailable);
        this.numberOfSeats = numberOfSeats;
        this.fuelType = fuelType;
    }

    @Override
    public double calculateRentalCost(int days){
        double cost = 0.0;
        if (numberOfSeats > 4 && fuelType.equals("Electric")) {
            cost = this.dailyRentalRate + 0.10;
        }
        return cost;
    }

    @Override
    public String toString() {
        return "Car{" +
                "numberOfSeats=" + numberOfSeats +
                ", fuelType='" + fuelType + '\'' +
                '}';
    }
}
