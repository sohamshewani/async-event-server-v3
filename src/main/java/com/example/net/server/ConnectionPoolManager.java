package com.example.net.server;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.DefaultEventExecutorGroup;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.concurrent.Promise;

public class ConnectionPoolManager {
    private final ConcurrentHashMap<Integer, Channel> connectionPool = new ConcurrentHashMap<>();
    private final EventExecutorGroup eventExecutorGroup = new DefaultEventExecutorGroup(10);

    public Channel getConnection(int socketId) {
        return connectionPool.get(socketId);
    }

    public void releaseConnection(int socketId, Channel channel) {
        channel.close().addListener((ChannelFutureListener) future -> {
            if (future.isSuccess()) {
                connectionPool.remove(socketId);
                eventExecutorGroup.execute(() -> {
                    try {
                        channel.close().sync();
                    } catch (InterruptedException e) {
                        logger.error("Error closing channel", e);
                    }
                });
            }
        });
    }

    public void initializeConnection(int socketId, Channel channel) {
        connectionPool.put(socketId, channel);
        channel.closeFuture().addListener((ChannelFutureListener) future -> {
            if (future.isSuccess()) {
                connectionPool.remove(socketId);
            }
        });
    }
}