package model; //encapsulation

public class Booking {

    private int id;
    private int vehicleId;
    private int userId;

    private String bookingDate;
    private String startDate;
    private String endDate;

    private int totalDays;
    private double ratePerDay;
    private double totalAmount;

    private String bookedBy;
    private String contact;
    private String status;

    // Default constructor
    public Booking() {}

    // Insert constructor
    public Booking(int vehicleId, int userId,
                   String bookingDate, String startDate, String endDate,
                   int totalDays, double ratePerDay, double totalAmount,
                   String bookedBy, String contact, String status) {

        this.vehicleId = vehicleId;
        this.userId = userId;
        this.bookingDate = bookingDate;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalDays = totalDays;
        this.ratePerDay = ratePerDay;
        this.totalAmount = totalAmount;
        this.bookedBy = bookedBy;
        this.contact = contact;
        this.status = status;
    }

    // Full constructor
    public Booking(int id, int vehicleId, int userId,
                   String bookingDate, String startDate, String endDate,
                   int totalDays, double ratePerDay, double totalAmount,
                   String bookedBy, String contact, String status) {

        this.id = id;
        this.vehicleId = vehicleId;
        this.userId = userId;
        this.bookingDate = bookingDate;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalDays = totalDays;
        this.ratePerDay = ratePerDay;
        this.totalAmount = totalAmount;
        this.bookedBy = bookedBy;
        this.contact = contact;
        this.status = status;
    }

    // Getters & Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getVehicleId() { return vehicleId; }
    public void setVehicleId(int vehicleId) { this.vehicleId = vehicleId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public int getTotalDays() { return totalDays; }
    public void setTotalDays(int totalDays) { this.totalDays = totalDays; }

    public double getRatePerDay() { return ratePerDay; }
    public void setRatePerDay(double ratePerDay) { this.ratePerDay = ratePerDay; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getBookedBy() { return bookedBy; }
    public void setBookedBy(String bookedBy) { this.bookedBy = bookedBy; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}