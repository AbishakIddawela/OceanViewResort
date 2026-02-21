package com.oceanview.model;

/**
 * Bill – Value Object representing a computed billing result.
 *
 * ARCHITECTURE: Model Layer – immutable result object from BillingService.
 * DESIGN PATTERN CONNECTION: Produced by the Strategy pattern implementations.
 * OOP: Immutable value object (all fields set in constructor, no setters).
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class Bill {

    // Immutable fields – set once via constructor
    private final int    reservationNumber;
    private final String guestName;
    private final String roomType;
    private final long   numberOfNights;
    private final double ratePerNight;
    private final double subtotal;
    private final double taxAmount;          // 10% tax
    private final double totalAmount;
    private final String generatedAt;

    // Tax rate constant
    public static final double TAX_RATE = 0.10;

    public Bill(int reservationNumber, String guestName, String roomType,
                long numberOfNights, double ratePerNight, String generatedAt) {
        this.reservationNumber = reservationNumber;
        this.guestName         = guestName;
        this.roomType          = roomType;
        this.numberOfNights    = numberOfNights;
        this.ratePerNight      = ratePerNight;
        this.subtotal          = numberOfNights * ratePerNight;
        this.taxAmount         = subtotal * TAX_RATE;
        this.totalAmount       = subtotal + taxAmount;
        this.generatedAt       = generatedAt;
    }

    // Read-only getters (immutable)
    public int    getReservationNumber() { return reservationNumber; }
    public String getGuestName()         { return guestName; }
    public String getRoomType()          { return roomType; }
    public long   getNumberOfNights()    { return numberOfNights; }
    public double getRatePerNight()      { return ratePerNight; }
    public double getSubtotal()          { return subtotal; }
    public double getTaxAmount()         { return taxAmount; }
    public double getTotalAmount()       { return totalAmount; }
    public String getGeneratedAt()       { return generatedAt; }

    @Override
    public String toString() {
        return String.format(
            "Bill[ResNo=%d, Guest=%s, Room=%s, Nights=%d, Rate=%.2f, Total=%.2f]",
            reservationNumber, guestName, roomType, numberOfNights, ratePerNight, totalAmount
        );
    }
}
