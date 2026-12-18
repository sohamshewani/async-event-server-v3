package com.example.net.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
class RequestHandlerTest {
    @Test
    void testRequestHandler() {
        RequestHandler handler = new RequestHandler();
        handler.handleRequest(null, null); // This test is more about ensuring no crashes and basic flow
    }
}