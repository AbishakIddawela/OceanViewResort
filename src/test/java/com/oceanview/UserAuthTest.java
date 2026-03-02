package com.oceanview;

import com.oceanview.service.impl.UserServiceImpl;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * UserAuthTest – JUnit 5 Tests for UserServiceImpl authentication
 *
 * TEST STRATEGY: Unit Testing – Authentication Layer
 *
 * TDD APPROACH: Tests written to validate the SHA-256 hashing mechanism
 * and the authentication contract independently of the database.
 *
 * NOTE: authenticate() tests against a live DB are integration tests.
 * Here we test the sha256() utility function directly (unit test).
 *
 * REQUIREMENT TRACEABILITY:
 * REQ-AUTH-01 → SHA-256 hash is deterministic → TC-AUTH-001
 * REQ-AUTH-02 → Empty input handled → TC-AUTH-003
 * REQ-AUTH-03 → Different inputs → diff hashes → TC-AUTH-002
 *
 * @author Ocean View Resort Development Team
 * @version 1.0.0
 */
@DisplayName("User Authentication Tests")
class UserAuthTest {

    // =====================================================================
    // TC-AUTH-001: SHA-256 hash should be deterministic
    // =====================================================================
    @Test
    @DisplayName("TC-AUTH-001: Same password should always produce same SHA-256 hash")
    void testSHA256IsDeterministic() {
        String hash1 = UserServiceImpl.sha256("admin123");
        String hash2 = UserServiceImpl.sha256("admin123");
        assertEquals(hash1, hash2, "SHA-256 hash must be deterministic");
    }

    // =====================================================================
    // TC-AUTH-002: Different passwords should produce different hashes
    // =====================================================================
    @Test
    @DisplayName("TC-AUTH-002: Different passwords should produce different SHA-256 hashes")
    void testDifferentPasswordsProduceDifferentHashes() {
        String hash1 = UserServiceImpl.sha256("admin123");
        String hash2 = UserServiceImpl.sha256("admin456");
        assertNotEquals(hash1, hash2, "Different passwords must produce different hashes");
    }

    // =====================================================================
    // TC-AUTH-003: Hash should be 64-character hex string (SHA-256 output)
    // =====================================================================
    @Test
    @DisplayName("TC-AUTH-003: SHA-256 hash should be a 64-character hex string")
    void testSHA256OutputLength() {
        String hash = UserServiceImpl.sha256("testpassword");
        assertEquals(64, hash.length(),
                "SHA-256 output should be exactly 64 hexadecimal characters");
        assertTrue(hash.matches("[0-9a-f]{64}"),
                "SHA-256 output should only contain lowercase hex characters");
    }

    // =====================================================================
    // TC-AUTH-004: Known hash for "admin123" (used in DB seed)
    // =====================================================================
    @Test
    @DisplayName("TC-AUTH-004: SHA-256 of 'admin123' should match known database value")
    void testKnownHash() {
        // SHA-256("admin123") =
        // 240be518fabd2724ddb6f04eeb1da5967448d7e831186422fc37de8e97a3ba9a
        String expectedHash = "240be518fabd2724ddb6f04eeb1da5967448d7e831186422fc37de8e97a3ba9a";
        String actualHash = UserServiceImpl.sha256("admin123");
        assertEquals(expectedHash, actualHash,
                "SHA-256 of 'admin123' must match the database seed hash");
    }

    // =====================================================================
    // TC-AUTH-005: Authenticate with null username returns empty
    // =====================================================================
    @Test
    @DisplayName("TC-AUTH-005: Null username should return empty Optional without exception")
    void testNullUsernameReturnsEmpty() {
        // Note: This test does NOT hit the DB – it tests null guard in UserServiceImpl
        // The actual authenticate() would need a DB for full integration testing
        var service = new UserServiceImpl();
        // Null handled by authentication guard in UserServiceImpl.authenticate()
        assertDoesNotThrow(() -> service.authenticate(null, "anypassword"),
                "Null username should be handled gracefully");
        assertTrue(service.authenticate(null, "anypassword").isEmpty(),
                "Null username should return empty Optional");
    }

    // =====================================================================
    // TC-AUTH-006: Empty password returns empty
    // =====================================================================
    @Test
    @DisplayName("TC-AUTH-006: Empty password should return empty Optional")
    void testEmptyPasswordReturnsEmpty() {
        var service = new UserServiceImpl();
        assertTrue(service.authenticate("admin", "").isEmpty(),
                "Empty password should return empty Optional");
    }
}
