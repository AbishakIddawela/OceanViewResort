package com.oceanview.service.strategy;

/**
 * SuiteRoomBillingStrategy – Concrete Strategy for Suite rooms.
 *
 * DESIGN PATTERN: Behavioral → Strategy Pattern (Concrete Implementation)
 * RATE: Rs. 25,000 per night
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class SuiteRoomBillingStrategy implements BillingStrategy {

    private static final double RATE_PER_NIGHT = 25000.00;
    private static final String ROOM_TYPE = "Suite";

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
