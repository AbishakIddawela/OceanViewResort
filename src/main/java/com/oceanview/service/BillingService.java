package com.oceanview.service;

import com.oceanview.model.Bill;
import com.oceanview.model.Reservation;

/**
 * BillingService – Business Layer Interface for billing computation.
 *
 * DESIGN PATTERN CONNECTION: Orchestrates Strategy pattern selection.
 * The implementation selects the correct BillingStrategy at runtime.
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
public interface BillingService {

    /**
     * Computes a complete Bill object for a given reservation.
     * Applies the appropriate BillingStrategy based on room type.
     *
     * @param reservation the reservation to bill
     * @return fully computed Bill object (immutable)
     */
    Bill computeBill(Reservation reservation);
}
