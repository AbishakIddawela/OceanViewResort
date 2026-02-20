package com.oceanview.model;

/**
 * Room – Room type entity model.
 *
 * ARCHITECTURE: Model Layer – represents a room category with rate.
 * DESIGN PATTERN CONNECTION: Each Room's rate_per_night feeds into
 * the BillingStrategy pattern implementations.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class Room {

    private int    id;
    private String roomType;           // Standard | Deluxe | Suite
    private double ratePerNight;
    private String description;
    private int    maxOccupancy;
    private boolean available;

    // Constructors
    public Room() {}

    public Room(String roomType, double ratePerNight, String description, int maxOccupancy) {
        this.roomType      = roomType;
        this.ratePerNight  = ratePerNight;
        this.description   = description;
        this.maxOccupancy  = maxOccupancy;
        this.available     = true;
    }

    // Getters & Setters
    public int getId()                     { return id; }
    public void setId(int id)              { this.id = id; }

    public String getRoomType()            { return roomType; }
    public void setRoomType(String rt)     { this.roomType = rt; }

    public double getRatePerNight()        { return ratePerNight; }
    public void setRatePerNight(double r)  { this.ratePerNight = r; }

    public String getDescription()         { return description; }
    public void setDescription(String d)   { this.description = d; }

    public int getMaxOccupancy()           { return maxOccupancy; }
    public void setMaxOccupancy(int m)     { this.maxOccupancy = m; }

    public boolean isAvailable()           { return available; }
    public void setAvailable(boolean a)    { this.available = a; }

    @Override
    public String toString() {
        return "Room{type='" + roomType + "', rate=" + ratePerNight + ", available=" + available + "}";
    }
}
