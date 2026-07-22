package com.vehicle;

public class Motorcycle extends Vehicle{

    private int engineCapacity;

    public Motorcycle(String vehicleId, String model, String manufacturer,
                      int year, double dailyRentalRate, boolean isAvailable, int engineCapacity){
        super(vehicleId, model, manufacturer, year, dailyRentalRate, isAvailable);
        this.engineCapacity = engineCapacity;
    }

    @Override
    public double calculateRentalCost(int days){
        double cost = 0.0;
        if (days > 7 ){
            cost = this.dailyRentalRate - (dailyRentalRate * 0.15);
        }
        return cost;
    }

    @Override
    public String toString() {
        return "Motorcycle{" +
                "engineCapacity=" + engineCapacity +
                '}';
    }
}
