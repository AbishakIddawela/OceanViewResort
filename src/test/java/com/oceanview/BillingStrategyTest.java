package com.oceanview;

import com.oceanview.service.strategy.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * BillingStrategyTest – JUnit 5 Unit Tests for the Strategy Pattern
 *
 * TEST STRATEGY: Unit Testing with TDD
 *
 * TDD RATIONALE: These tests were written BEFORE implementing the strategy
 * classes. This demonstrates the Red-Green-Refactor cycle:
 * RED → Test fails because strategies don't exist yet
 * GREEN → Strategy implementations make tests pass
 * REFACTOR → Code is cleaned while tests remain green
 *
 * REQUIREMENT TRACEABILITY:
 * REQ-BILL-01 → Standard: Rs. 10,000/night → TC-STR-001, TC-STR-004
 * REQ-BILL-02 → Deluxe: Rs. 15,000/night → TC-STR-002, TC-STR-005
 * REQ-BILL-03 → Suite: Rs. 25,000/night → TC-STR-003, TC-STR-006
 * REQ-BILL-04 → Invalid nights → TC-STR-007, TC-STR-008
 *
 * COVERAGE TARGET: 100% of BillingStrategy implementations
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
@DisplayName("Billing Strategy Pattern Tests")
class BillingStrategyTest {

    private BillingStrategy standard;
    private BillingStrategy deluxe;
    private BillingStrategy suite;

    @BeforeEach
    void setUp() {
        standard = new StandardRoomBillingStrategy();
        deluxe = new DeluxeRoomBillingStrategy();
        suite = new SuiteRoomBillingStrategy();
    }

    // =====================================================================
    // TC-STR-001: Standard room – 1 night
    // =====================================================================
    @Test
    @DisplayName("TC-STR-001: Standard room 1-night cost should be Rs. 10,000")
    void testStandardRoomOneNight() {
        assertEquals(10000.00, standard.calculateTotal(1), 0.001,
                "Standard 1 night should be Rs. 10,000");
    }

    // =====================================================================
    // TC-STR-002: Deluxe room – 1 night
    // =====================================================================
    @Test
    @DisplayName("TC-STR-002: Deluxe room 1-night cost should be Rs. 15,000")
    void testDeluxeRoomOneNight() {
        assertEquals(15000.00, deluxe.calculateTotal(1), 0.001);
    }

    // =====================================================================
    // TC-STR-003: Suite room – 1 night
    // =====================================================================
    @Test
    @DisplayName("TC-STR-003: Suite room 1-night cost should be Rs. 25,000")
    void testSuiteRoomOneNight() {
        assertEquals(25000.00, suite.calculateTotal(1), 0.001);
    }

    // =====================================================================
    // TC-STR-004: Standard room – 3 nights (sample test from Help section)
    // =====================================================================
    @Test
    @DisplayName("TC-STR-004: Standard room 3-night cost should be Rs. 30,000")
    void testStandardRoomThreeNights() {
        assertEquals(30000.00, standard.calculateTotal(3), 0.001);
    }

    // =====================================================================
    // TC-STR-005: Deluxe room – 5 nights
    // =====================================================================
    @Test
    @DisplayName("TC-STR-005: Deluxe room 5-night cost should be Rs. 75,000")
    void testDeluxeRoomFiveNights() {
        assertEquals(75000.00, deluxe.calculateTotal(5), 0.001);
    }

    // =====================================================================
    // TC-STR-006: Suite room – sample reservation in seed data (5 nights)
    // =====================================================================
    @Test
    @DisplayName("TC-STR-006: Suite room 5-night cost should be Rs. 125,000")
    void testSuiteRoomFiveNights() {
        assertEquals(125000.00, suite.calculateTotal(5), 0.001);
    }

    // =====================================================================
    // TC-STR-007: Zero nights should throw exception
    // =====================================================================
    @Test
    @DisplayName("TC-STR-007: Zero nights should throw IllegalArgumentException")
    void testZeroNightsThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> standard.calculateTotal(0),
                "Zero nights should not be accepted");
    }

    // =====================================================================
    // TC-STR-008: Negative nights should throw exception
    // =====================================================================
    @Test
    @DisplayName("TC-STR-008: Negative nights should throw IllegalArgumentException")
    void testNegativeNightsThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> deluxe.calculateTotal(-2),
                "Negative nights should not be accepted");
    }

    // =====================================================================
    // TC-STR-009: getRoomType() returns correct string for each strategy
    // =====================================================================
    @Test
    @DisplayName("TC-STR-009: Each strategy should return correct room type string")
    void testGetRoomType() {
        assertEquals("Standard", standard.getRoomType());
        assertEquals("Deluxe", deluxe.getRoomType());
        assertEquals("Suite", suite.getRoomType());
    }

    // =====================================================================
    // TC-STR-010: getRatePerNight() returns correct rate
    // =====================================================================
    @Test
    @DisplayName("TC-STR-010: Each strategy should return the correct rate per night")
    void testGetRatePerNight() {
        assertEquals(10000.00, standard.getRatePerNight(), 0.001);
        assertEquals(15000.00, deluxe.getRatePerNight(), 0.001);
        assertEquals(25000.00, suite.getRatePerNight(), 0.001);
    }
}
