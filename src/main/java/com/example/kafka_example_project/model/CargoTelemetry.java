package com.example.kafka_example_project.model;

public class CargoTelemetry {

    private String vehicleId;
    private double latitude;
    private double longitude;

    // Boş Constructor (Spring'in JSON dönüşümleri için bu şarttır)
    public CargoTelemetry() {
    }

    // Parametreli Constructor (Kolayca yeni veri üretmek için)
    public CargoTelemetry(String vehicleId, double latitude, double longitude) {
        this.vehicleId = vehicleId;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // GETTER - SETTER METOTLARI
    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}
