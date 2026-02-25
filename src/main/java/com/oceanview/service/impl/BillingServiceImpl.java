package com.oceanview.service.impl;

import com.oceanview.model.Bill;
import com.oceanview.model.Reservation;
import com.oceanview.service.BillingService;
import com.oceanview.service.strategy.BillingStrategy;
import com.oceanview.service.strategy.DeluxeRoomBillingStrategy;
import com.oceanview.service.strategy.StandardRoomBillingStrategy;
import com.oceanview.service.strategy.SuiteRoomBillingStrategy;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * BillingServiceImpl – Orchestrates the Strategy Pattern for billing.
 *
 * DESIGN PATTERN: Behavioural → Strategy Pattern
 *
 * COLLECTION: HashMap<String, BillingStrategy>
 * JUSTIFICATION: Maps room type strings to strategy objects with O(1) lookup.
 * This avoids a switch-case/if-else chain, adhering to Open/Closed Principle.
 * Adding a new room type requires ONLY: (1) create new strategy class,
 * (2) add one line to the strategyMap initialization — no existing code
 * changes.
 *
 * CRITICAL EVALUATION:
 * ADVANTAGE: Runtime flexibility, Open/Closed compliance, clean separation.
 * LIMITATION: All strategies must be registered at startup (static map).
 * A dynamic plugin mechanism would be needed for truly runtime
 * strategy injection — acceptable trade-off for academic scope.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public class BillingServiceImpl implements BillingService {

    private static final Logger logger = Logger.getLogger(BillingServiceImpl.class.getName());

    // COLLECTION: HashMap maps room type → BillingStrategy (O(1) lookup)
    // Justification: avoids if-else chain, supports Open/Closed Principle
    private final Map<String, BillingStrategy> strategyMap;

    public BillingServiceImpl() {
        // Initialising the strategy registry at construction time
        strategyMap = new HashMap<>();
        strategyMap.put("Standard", new StandardRoomBillingStrategy());
        strategyMap.put("Deluxe", new DeluxeRoomBillingStrategy());
        strategyMap.put("Suite", new SuiteRoomBillingStrategy());
    }

    /**
     * Computes the complete Bill for a given reservation.
     * Uses the Strategy pattern to select the correct pricing algorithm.
     *
     * @param reservation the reservation to compute billing for
     * @return fully computed, immutable Bill value object
     */
    @Override
    public Bill computeBill(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null for billing.");
        }

        // Runtime strategy selection via HashMap lookup (O(1))
        BillingStrategy strategy = strategyMap.get(reservation.getRoomType());

        if (strategy == null) {
            // Fallback to Standard if unknown room type (defensive programming)
            logger.warning("Unknown room type: " + reservation.getRoomType() + ". Defaulting to Standard rate.");
            strategy = new StandardRoomBillingStrategy();
        }

        // Calculate number of nights
        LocalDate checkIn = reservation.getCheckInDate();
        LocalDate checkOut = reservation.getCheckOutDate();
        long numberOfNights = ChronoUnit.DAYS.between(checkIn, checkOut);

        if (numberOfNights <= 0) {
            throw new IllegalArgumentException("Invalid date range: check-out must be after check-in.");
        }

        // Delegate calculation to the selected strategy
        double total = strategy.calculateTotal(numberOfNights);

        String generatedAt = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy"));

        logger.info(String.format("Bill computed: resNo=%d, room=%s, nights=%d, total=%.2f",
                reservation.getReservationNumber(), reservation.getRoomType(), numberOfNights, total));

        return new Bill(
                reservation.getReservationNumber(),
                reservation.getGuestName(),
                reservation.getRoomType(),
                numberOfNights,
                strategy.getRatePerNight(),
                generatedAt);
    }
}
