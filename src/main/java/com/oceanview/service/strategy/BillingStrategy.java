package com.oceanview.service.strategy;

/**
 * BillingStrategy – Strategy Pattern Interface for room billing.
 *
 * <p>
 * Design Pattern: Behavioral → Strategy.
 * </p>
 * <p>
 * Justification: Each room type (Standard, Deluxe, Suite) has a distinct
 * nightly
 * rate. The Strategy pattern encapsulates each algorithm in a separate class,
 * avoiding switch/if-else chains. Adding a new room type (e.g., Presidential
 * Suite)
 * requires ONLY a new implementing class – no existing code is modified
 * (Open/Closed Principle).
 * </p>
 *
 * <p>
 * UML: {@code BillingServiceImpl} aggregates {@code BillingStrategy}.
 * Concrete strategies (Standard, Deluxe, Suite) implement this interface.
 * </p>
 *
 * @author Ocean View Resort Dev Team
 * @version 1.0.0
 */
public interface BillingStrategy {

    /**
     * Calculates total billing amount for the given stay duration.
     * 
     * @param numberOfNights number of nights (must be &gt; 0)
     * @return total amount in LKR
     * @throws IllegalArgumentException if numberOfNights &le; 0
     */
    double calculateTotal(long numberOfNights);

    /** @return nightly rate for this room type in LKR */
    double getRatePerNight();

    /** @return room type label (e.g., "Standard") used as HashMap key */
    String getRoomType();
}
