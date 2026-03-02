package com.oceanview;

import com.oceanview.model.Reservation;
import com.oceanview.service.impl.ReservationServiceImpl;
import org.junit.jupiter.api.*;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

/**
 * ReservationServiceTest – JUnit 5 Tests for ReservationServiceImpl
 *
 * TEST STRATEGY: Business Logic / Validation Testing
 *
 * NOTE: Tests that require database connectivity are marked with database flag.
 * Pure business-rule validation tests do NOT require DB (they test service
 * validation logic which throws IllegalArgumentException before hitting the
 * DAO).
 *
 * TDD CYCLE EVIDENCE:
 * Each test maps to a business rule that was defined before implementation:
 * Rule 1 → TC-SRV-001 (null reservation)
 * Rule 2 → TC-SRV-002 (blank guest name)
 * Rule 3 → TC-SRV-003 (invalid check-out before check-in)
 * Rule 4 → TC-SRV-004 (invalid room type)
 * Rule 5 → TC-SRV-005 (contact too short)
 * Rule 6 → TC-SRV-006 (past check-in date)
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
@DisplayName("Reservation Service Validation Tests")
class ReservationServiceTest {

    private ReservationServiceImpl service;
    private static final LocalDate FUTURE_DATE = LocalDate.now().plusDays(10);
    private static final LocalDate FUTURE_DATE2 = LocalDate.now().plusDays(15);

    @BeforeEach
    void setUp() {
        service = new ReservationServiceImpl();
    }

    // =====================================================================
    // TC-SRV-001: Null reservation throws exception
    // =====================================================================
    @Test
    @DisplayName("TC-SRV-001: Null reservation object should throw IllegalArgumentException")
    void testNullReservationThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> service.createReservation(null),
                "Null reservation must throw IllegalArgumentException");
    }

    // =====================================================================
    // TC-SRV-002: Blank guest name validation
    // =====================================================================
    @Test
    @DisplayName("TC-SRV-002: Blank guest name should fail validation")
    void testBlankGuestNameFails() {
        Reservation r = makeValidReservation();
        r.setGuestName("");
        assertThrows(IllegalArgumentException.class,
                () -> service.createReservation(r),
                "Empty guest name should not pass validation");
    }

    // =====================================================================
    // TC-SRV-003: Check-out before check-in
    // =====================================================================
    @Test
    @DisplayName("TC-SRV-003: Check-out date before check-in should fail validation")
    void testCheckOutBeforeCheckIn() {
        Reservation r = makeValidReservation();
        r.setCheckOutDate(r.getCheckInDate().minusDays(1)); // Deliberately invalid
        assertThrows(IllegalArgumentException.class,
                () -> service.createReservation(r),
                "Check-out before check-in must throw exception");
    }

    // =====================================================================
    // TC-SRV-004: Invalid room type
    // =====================================================================
    @Test
    @DisplayName("TC-SRV-004: Invalid room type should fail validation")
    void testInvalidRoomTypeFails() {
        Reservation r = makeValidReservation();
        r.setRoomType("Presidential"); // Not a valid type
        assertThrows(IllegalArgumentException.class,
                () -> service.createReservation(r),
                "Unknown room type should throw exception");
    }

    // =====================================================================
    // TC-SRV-005: Contact number too short
    // =====================================================================
    @Test
    @DisplayName("TC-SRV-005: Contact number shorter than 10 digits should fail")
    void testShortContactNumberFails() {
        Reservation r = makeValidReservation();
        r.setContactNumber("077"); // Only 3 digits
        assertThrows(IllegalArgumentException.class,
                () -> service.createReservation(r),
                "Short contact number should fail validation");
    }

    // =====================================================================
    // TC-SRV-006: Past check-in date
    // =====================================================================
    @Test
    @DisplayName("TC-SRV-006: Check-in date in the past should fail validation")
    void testPastCheckInDateFails() {
        Reservation r = makeValidReservation();
        r.setCheckInDate(LocalDate.now().minusDays(3)); // Past date
        r.setCheckOutDate(LocalDate.now().minusDays(1)); // Also past
        assertThrows(IllegalArgumentException.class,
                () -> service.createReservation(r));
    }

    // =====================================================================
    // TC-SRV-007: Valid reservation should pass all validation checks
    // (Only validates before hitting DB – DAO call may fail without DB)
    // =====================================================================
    @Test
    @DisplayName("TC-SRV-007: Valid reservation should pass business validation")
    void testValidReservationPassesValidation() {
        Reservation r = makeValidReservation();
        // If validation passes, it will attempt DB call which may throw
        // RuntimeException
        // We verify it does NOT throw IllegalArgumentException (validation error)
        try {
            service.createReservation(r);
        } catch (RuntimeException e) {
            // RuntimeException from DB is acceptable – we only care validation passed
            assertFalse(e instanceof IllegalArgumentException,
                    "Valid reservation should not fail business validation");
        }
    }

    // =====================================================================
    // TC-SRV-008: Zero reservation number fails
    // =====================================================================
    @Test
    @DisplayName("TC-SRV-008: Zero reservation number should fail validation")
    void testZeroReservationNumberFails() {
        Reservation r = makeValidReservation();
        r.setReservationNumber(0);
        assertThrows(IllegalArgumentException.class,
                () -> service.createReservation(r));
    }

    // =====================================================================
    // HELPER: Creates a valid Reservation object for testing
    // =====================================================================
    private Reservation makeValidReservation() {
        return new Reservation(
                9999,
                "Test Guest",
                "Test Address, Galle",
                "0771234567",
                "Standard",
                FUTURE_DATE,
                FUTURE_DATE2);
    }
}
