package com.vehicle;

public abstract class Vehicle {
    private String vehicleId;
    private String model;
    private String manufacturer;
    private int year;
    protected double dailyRentalRate;
    private boolean isAvailable;

    public Vehicle(String vehicleId, String model, String manufacturer, int year, double dailyRentalRate, boolean isAvailable){
        this.vehicleId = vehicleId;
        this.model = model;
        this.manufacturer = manufacturer;
        if (year >= 1888){
            this.year = year;
        }else throw new IllegalArgumentException("Year is not valid.");
        if (dailyRentalRate <= 0.0) {
            throw new IllegalArgumentException("Daily rental rate must be more than 0.0");
        } else {
            this.dailyRentalRate = dailyRentalRate;
        }
        this.isAvailable = true;
    }
    //Getters


    public boolean isAvailable() {
        return isAvailable;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public double getDailyRentalRate() {
        return dailyRentalRate;
    }

    public abstract double calculateRentalCost(int days);

    public void rentVehicle(){
        if (isAvailable){
            this.isAvailable = false;
        }else {
            throw new IllegalArgumentException("Vehicle already rented!");
        }
    }

    public void returnVehicle(){
        if (!isAvailable) {
            System.out.println("Vehicle returned.");
            this.isAvailable = true;
        }
    }
}
