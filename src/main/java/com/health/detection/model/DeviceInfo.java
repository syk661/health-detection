package com.health.detection.model;

public record DeviceInfo(
        String portName,   // 串口名称
        String model,      // 设备型号
        String version,    // 固件版本
        boolean connected  // 连接状态
) {}