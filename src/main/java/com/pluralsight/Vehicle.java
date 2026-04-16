package com.pluralsight;

public class Vehicle {
    // 1. Data Members (The Private Secrets)
    private long vehicleId;
    private String makeModel;
    private String color;
    private int odometerReading;
    private float price;

    // 2. The Constructor (The Introduction - Notice the commas!)
    public Vehicle(long vehicleId, String makeModel, String color, int odometerReading, float price) {
        this.vehicleId = vehicleId;
        this.makeModel = makeModel;
        this.color = color;
        this.odometerReading = odometerReading;
        this.price = price;
    }

    // 3. Getters (So Haruhi can read the data)
    public long getVehicleId() { return vehicleId; }
    public String getMakeModel() { return makeModel; }
    public String getColor() { return color; }
    public int getOdometerReading() { return odometerReading; }
    public float getPrice() { return price; }
}











