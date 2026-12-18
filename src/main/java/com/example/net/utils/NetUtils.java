package com.example.net.utils;

public class NetUtils {
    public static int calculatePort(int basePort, int instanceId) {
        return basePort + instanceId;
    }
}