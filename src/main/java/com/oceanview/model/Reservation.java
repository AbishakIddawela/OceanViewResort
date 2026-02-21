package com.oceanview.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Reservation – Core Domain Model (Entity)
 *
 * ARCHITECTURE: Model Layer (Data Tier Entity)
 * SOLID PRINCIPLE: Single Responsibility – represents only guest reservation data.
 * OOP PRINCIPLES: Encapsulation via private fields + public getters/setters.
 *
 * This class serves as the primary data transfer object between the
 * DAO layer (persistence), Service layer (business logic), and Servlet
 * layer (presentation). It is intentionally free of business logic
 * (see ReservationServiceImpl for validation and calculations).
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class Reservation {

    // =====================================================================
    // Fields – all private (Encapsulation)
    // =====================================================================
    private int    id;                    // Database auto-generated primary key
    private int    reservationNumber;     // Business key (user-assigned unique ID)
    private String guestName;
    private String address;
    private String contactNumber;
    private String roomType;             // Must match Room.roomType (FK constraint)
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalAmount;
    private String status;               // CONFIRMED | CANCELLED | CHECKED_IN | CHECKED_OUT
    private String createdBy;
    private java.sql.Timestamp createdAt;

    // =====================================================================
    // Constructors
    // =====================================================================

    /** Default constructor – required for JDBC row mapping */
    public Reservation() {}

    /**
     * Full constructor for creating a new reservation from servlet input.
     * The 'id' and 'createdAt' are assigned by the database.
     */
    public Reservation(int reservationNumber, String guestName, String address,
                       String contactNumber, String roomType,
                       LocalDate checkInDate, LocalDate checkOutDate) {
        this.reservationNumber = reservationNumber;
        this.guestName         = guestName;
        this.address           = address;
        this.contactNumber     = contactNumber;
        this.roomType          = roomType;
        this.checkInDate       = checkInDate;
        this.checkOutDate      = checkOutDate;
        this.status            = "CONFIRMED";
    }

    // =====================================================================
    // Getters & Setters – strict encapsulation
    // =====================================================================

    public int getId()                        { return id; }
    public void setId(int id)                 { this.id = id; }

    public int getReservationNumber()         { return reservationNumber; }
    public void setReservationNumber(int n)   { this.reservationNumber = n; }

    public String getGuestName()              { return guestName; }
    public void setGuestName(String n)        { this.guestName = n; }

    public String getAddress()                { return address; }
    public void setAddress(String a)          { this.address = a; }

    public String getContactNumber()          { return contactNumber; }
    public void setContactNumber(String c)    { this.contactNumber = c; }

    public String getRoomType()               { return roomType; }
    public void setRoomType(String rt)        { this.roomType = rt; }

    public LocalDate getCheckInDate()         { return checkInDate; }
    public void setCheckInDate(LocalDate d)   { this.checkInDate = d; }

    public LocalDate getCheckOutDate()        { return checkOutDate; }
    public void setCheckOutDate(LocalDate d)  { this.checkOutDate = d; }

    public double getTotalAmount()            { return totalAmount; }
    public void setTotalAmount(double a)      { this.totalAmount = a; }

    public String getStatus()                 { return status; }
    public void setStatus(String s)           { this.status = s; }

    public String getCreatedBy()              { return createdBy; }
    public void setCreatedBy(String cb)       { this.createdBy = cb; }

    public java.sql.Timestamp getCreatedAt()              { return createdAt; }
    public void setCreatedAt(java.sql.Timestamp ts)       { this.createdAt = ts; }

    // =====================================================================
    // Object Contract Methods
    // =====================================================================

    /**
     * Two reservations are equal if they share the same reservation number.
     * Used in HashSet duplicate detection and collection operations.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reservation)) return false;
        Reservation that = (Reservation) o;
        return reservationNumber == that.reservationNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(reservationNumber);
    }

    @Override
    public String toString() {
        return "Reservation{" +
               "resNo=" + reservationNumber +
               ", guest='" + guestName + '\'' +
               ", room=" + roomType +
               ", checkIn=" + checkInDate +
               ", checkOut=" + checkOutDate +
               ", status='" + status + '\'' +
               '}';
    }
}
