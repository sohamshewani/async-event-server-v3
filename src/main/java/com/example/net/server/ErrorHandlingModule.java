package com.example.net.server;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ErrorHandlingModule {
    private static final Logger logger = LogManager.getLogger(ErrorHandlingModule.class);

    public void handleInvalidRequest(ChannelHandlerContext ctx) {
        logger.error("Invalid request received");
        ctx.writeAndFlush("Invalid request, please try again.");
    }
}