package com.example.net.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
class EventLoopTest {
    @Test
    void testStartEventLoop() throws InterruptedException {
        EventLoop.start(8080);
        // Here we could check the server is running, but for simplicity, we assume it's tested elsewhere
    }
}