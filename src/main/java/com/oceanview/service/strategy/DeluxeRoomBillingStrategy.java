package com.oceanview.service.strategy;

/**
 * DeluxeRoomBillingStrategy – Concrete Strategy for Deluxe rooms.
 *
 * DESIGN PATTERN: Behavioral → Strategy Pattern (Concrete Implementation)
 * RATE: Rs. 15,000 per night
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class DeluxeRoomBillingStrategy implements BillingStrategy {

    private static final double RATE_PER_NIGHT = 15000.00;
    private static final String ROOM_TYPE = "Deluxe";

    @Override
    public double calculateTotal(long numberOfNights) {
        if (numberOfNights <= 0) {
            throw new IllegalArgumentException("Number of nights must be greater than zero.");
        }
        return numberOfNights * RATE_PER_NIGHT;
    }

    @Override
    public double getRatePerNight() {
        return RATE_PER_NIGHT;
    }

    @Override
    public String getRoomType() {
        return ROOM_TYPE;
    }
}
