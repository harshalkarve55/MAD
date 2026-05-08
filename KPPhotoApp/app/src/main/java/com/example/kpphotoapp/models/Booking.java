package com.example.kpphotoapp.models;

public class Booking {
    private String bookingId;
    private String customerId;
    private String photographerId;
    private String date;
    private String time;
    private String eventType;
    private String budget;
    private String status; // "Pending", "Accepted", "Rejected", "Completed"
    private String customerName;
    private String photographerName;

    public Booking() {}

    public Booking(String bookingId, String customerId, String photographerId, String date, String time, String eventType, String budget, String status) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.photographerId = photographerId;
        this.date = date;
        this.time = time;
        this.eventType = eventType;
        this.budget = budget;
        this.status = status;
    }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getPhotographerId() { return photographerId; }
    public void setPhotographerId(String photographerId) { this.photographerId = photographerId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getBudget() { return budget; }
    public void setBudget(String budget) { this.budget = budget; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getPhotographerName() { return photographerName; }
    public void setPhotographerName(String photographerName) { this.photographerName = photographerName; }
}
