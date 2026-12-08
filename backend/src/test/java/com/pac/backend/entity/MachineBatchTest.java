package com.pac.backend.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;

import org.junit.jupiter.api.Test;

class MachineBatchTest {

    @Test
    void initializesUpdatedAtWithoutOpeningBatch() {
        MachineBatch batch = new MachineBatch();

        batch.initializeUpdatedAt();

        assertEquals(MachineBatch.Status.PAUSED, batch.getStatus());
        assertNotNull(batch.getUpdatedAt());
        assertNull(batch.getOpenedAt());
    }

    @Test
    void refreshesOpenedAtWhenStatusTransitionsToRunning() {
        MachineBatch batch = new MachineBatch();
        Instant originalOpenedAt = Instant.parse("2024-01-01T00:00:00Z");
        batch.setOpenedAt(originalOpenedAt);

        batch.setStatus(MachineBatch.Status.PAUSED);
        assertEquals(originalOpenedAt, batch.getOpenedAt());

        batch.setStatus(MachineBatch.Status.RUNNING);
        Instant reopenedAt = batch.getOpenedAt();
        assertTrue(reopenedAt.isAfter(originalOpenedAt));

        batch.setStatus(MachineBatch.Status.RUNNING);
        assertEquals(reopenedAt, batch.getOpenedAt());
    }

    @Test
    void setsClosedAtWhenStatusTransitionsToClosed() {
        MachineBatch batch = new MachineBatch();

        assertNull(batch.getClosedAt());

        batch.setStatus(MachineBatch.Status.CLOSED);
        Instant closedAt = batch.getClosedAt();
        assertNotNull(closedAt);

        batch.setStatus(MachineBatch.Status.CLOSED);
        assertEquals(closedAt, batch.getClosedAt());
    }
}
