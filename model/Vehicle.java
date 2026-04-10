package model;

public class Vehicle {

    private int id;
    private String vehicleName;
    private String model;
    private String brand;
    private String vehicleNumber;
    private String color;
    private String type;
    private String fuelType;
    private int capacity;
    private String status;

    // Default constructor
    public Vehicle() {}

    // Insert constructor (without id)
    public Vehicle(String vehicleName, String model, String brand,
                   String vehicleNumber, String color, String type,
                   String fuelType, int capacity, String status) {

        this.vehicleName = vehicleName;
        this.model = model;
        this.brand = brand;
        this.vehicleNumber = vehicleNumber;
        this.color = color;
        this.type = type;
        this.fuelType = fuelType;
        this.capacity = capacity;
        this.status = status;
    }

    // Full constructor
    public Vehicle(int id, String vehicleName, String model, String brand,
                   String vehicleNumber, String color, String type,
                   String fuelType, int capacity, String status) {

        this.id = id;
        this.vehicleName = vehicleName;
        this.model = model;
        this.brand = brand;
        this.vehicleNumber = vehicleNumber;
        this.color = color;
        this.type = type;
        this.fuelType = fuelType;
        this.capacity = capacity;
        this.status = status;
    }

    // Getters & Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getVehicleName() { return vehicleName; }
    public void setVehicleName(String vehicleName) { this.vehicleName = vehicleName; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getFuelType() { return fuelType; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // 🔥 Important for ComboBox display
    @Override
    public String toString() {
        return vehicleName + " (" + vehicleNumber + ")";
    }
}