package com.example.net.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
class ConnectionPoolManagerTest {
    @Test
    void testConnectionPoolManager() {
        ConnectionPoolManager manager = new ConnectionPoolManager();
        int socketId = 1;
        Channel channel = null; // Assume channel is properly initialized
        manager.initializeConnection(socketId, channel);
        assertTrue(manager.getConnection(socketId) != null);
        manager.releaseConnection(socketId, channel);
        assertNull(manager.getConnection(socketId));
    }
}