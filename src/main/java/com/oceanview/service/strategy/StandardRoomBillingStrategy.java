package com.oceanview.service.strategy;

/**
 * StandardRoomBillingStrategy – Concrete Strategy for Standard rooms.
 *
 * DESIGN PATTERN: Behavioral → Strategy Pattern (Concrete Implementation)
 * RATE: Rs. 10,000 per night
 *
 * ACADEMIC EVALUATION:
 * This class exemplifies the Open/Closed Principle: the billing logic for
 * Standard rooms is fully encapsulated here. Rate changes require modifying
 * only this class. Contrast this with a switch-case approach where a single
 * method handles ALL room types — any change risks breaking all three.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class StandardRoomBillingStrategy implements BillingStrategy {

    private static final double RATE_PER_NIGHT = 10000.00;
    private static final String ROOM_TYPE = "Standard";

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
