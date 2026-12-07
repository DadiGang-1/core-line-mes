package com.pac.backend.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class MachineDirectoryConfigTest {

    @Test
    void recordsScanTimeOnlyWhenScanIsRecorded() {
        MachineDirectoryConfig config = new MachineDirectoryConfig();

        config.onCreation();
        assertNull(config.getLastScanAt());
        assertNotNull(config.getUpdatedAt());

        config.onScan();
        assertNotNull(config.getLastScanAt());
        assertEquals(config.getLastScanAt(), config.getUpdatedAt());
    }
}
