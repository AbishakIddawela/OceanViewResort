package com.oceanview;

import com.oceanview.model.Bill;
import com.oceanview.model.Reservation;
import com.oceanview.service.BillingService;
import com.oceanview.service.impl.BillingServiceImpl;
import org.junit.jupiter.api.*;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

/**
 * BillingServiceTest – JUnit 5 Integration Tests for BillingServiceImpl
 *
 * TEST STRATEGY: Service Layer Testing
 *
 * TESTS: BillingServiceImpl is tested with real Strategy implementations.
 * This validates: correct strategy selection, Bill object construction,
 * tax calculation, and edge case handling.
 *
 * REQUIREMENT TRACEABILITY:
 * REQ-BILL-05 → Bill includes Tax (10%) → TC-SVC-003
 * REQ-BILL-06 → Bill computed for all rooms → TC-SVC-001, 002, 003
 * REQ-BILL-07 → Invalid reservation = exception → TC-SVC-004
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
@DisplayName("Billing Service Tests")
class BillingServiceTest {

    private BillingService billingService;
    private Reservation standardReservation;
    private Reservation deluxeReservation;
    private Reservation suiteReservation;

    @BeforeEach
    void setUp() {
        billingService = new BillingServiceImpl();

        // Standard: 3 nights → expected total (incl. tax): 10000*3 + 10% = 33,000
        standardReservation = new Reservation(
                2001, "John Test", "Test Address", "0770000001", "Standard",
                LocalDate.of(2026, 7, 1), LocalDate.of(2026, 7, 4));

        // Deluxe: 2 nights → 15000*2 + 10% = 33,000
        deluxeReservation = new Reservation(
                2002, "Aisha Test", "Test Address", "0770000002", "Deluxe",
                LocalDate.of(2026, 7, 10), LocalDate.of(2026, 7, 12));

        // Suite: 5 nights → 25000*5 + 10% = 137,500
        suiteReservation = new Reservation(
                2003, "Mike Test", "Test Address", "0770000003", "Suite",
                LocalDate.of(2026, 8, 1), LocalDate.of(2026, 8, 6));
    }

    // =====================================================================
    // TC-SVC-001: Standard room billing
    // =====================================================================
    @Test
    @DisplayName("TC-SVC-001: Standard 3-night bill total should be Rs. 33,000 (incl. 10% tax)")
    void testStandardRoomBilling() {
        Bill bill = billingService.computeBill(standardReservation);
        assertNotNull(bill);
        assertEquals(2001, bill.getReservationNumber());
        assertEquals(3, bill.getNumberOfNights());
        assertEquals(30000.00, bill.getSubtotal(), 0.001);
        assertEquals(3000.00, bill.getTaxAmount(), 0.001);
        assertEquals(33000.00, bill.getTotalAmount(), 0.001);
    }

    // =====================================================================
    // TC-SVC-002: Deluxe room billing
    // =====================================================================
    @Test
    @DisplayName("TC-SVC-002: Deluxe 2-night bill total should be Rs. 33,000 (incl. 10% tax)")
    void testDeluxeRoomBilling() {
        Bill bill = billingService.computeBill(deluxeReservation);
        assertEquals(2, bill.getNumberOfNights());
        assertEquals(30000.00, bill.getSubtotal(), 0.001);
        assertEquals(33000.00, bill.getTotalAmount(), 0.001);
    }

    // =====================================================================
    // TC-SVC-003: Suite room billing
    // =====================================================================
    @Test
    @DisplayName("TC-SVC-003: Suite 5-night bill total should be Rs. 137,500 (incl. 10% tax)")
    void testSuiteRoomBilling() {
        Bill bill = billingService.computeBill(suiteReservation);
        assertEquals(5, bill.getNumberOfNights());
        assertEquals(125000.00, bill.getSubtotal(), 0.001);
        assertEquals(12500.00, bill.getTaxAmount(), 0.001);
        assertEquals(137500.00, bill.getTotalAmount(), 0.001);
    }

    // =====================================================================
    // TC-SVC-004: Null reservation
    // =====================================================================
    @Test
    @DisplayName("TC-SVC-004: Null reservation should throw IllegalArgumentException")
    void testNullReservationThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> billingService.computeBill(null));
    }

    // =====================================================================
    // TC-SVC-005: Bill contains correct guest name
    // =====================================================================
    @Test
    @DisplayName("TC-SVC-005: Bill should contain correct guest name")
    void testBillContainsGuestName() {
        Bill bill = billingService.computeBill(standardReservation);
        assertEquals("John Test", bill.getGuestName());
    }

    // =====================================================================
    // TC-SVC-006: Bill room type matches reservation
    // =====================================================================
    @Test
    @DisplayName("TC-SVC-006: Bill room type should match reservation room type")
    void testBillRoomTypeMatchesReservation() {
        Bill bill = billingService.computeBill(standardReservation);
        assertEquals("Standard", bill.getRoomType());
    }
}
