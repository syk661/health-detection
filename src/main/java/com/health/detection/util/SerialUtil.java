package com.health.detection.util;

import com.fazecast.jSerialComm.SerialPort;

public class SerialUtil {
    // 检查串口是否存在
    public static boolean portExists(String portName) {
        for (SerialPort port : SerialPort.getCommPorts()) {
            if (port.getSystemPortName().equals(portName)) {
                return true;
            }
        }
        return false;
    }
}