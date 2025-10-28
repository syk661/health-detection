package com.health.detection.controller;

import com.fazecast.jSerialComm.SerialPort;
import com.health.detection.view.DetectionView;
import com.health.detection.util.LogUtil;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;

public class SerialController {
    private static final Logger logger = LogUtil.getLogger(SerialController.class);
    private final DetectionView detectionView;
    private SerialPort serialPort;

    public SerialController(DetectionView view) {
        this.detectionView = view;
    }

    // 获取可用串口列表
    public List<String> listAvailablePorts() {
        List<String> ports = new ArrayList<>();
        for (SerialPort port : SerialPort.getCommPorts()) {
            ports.add(port.getSystemPortName() + " (" + port.getDescriptivePortName() + ")");
        }
        return ports;
    }

    // 连接串口
    public boolean connect(String portName, int baudRate) {
        // 提取系统端口名（如从"COM1 (USB Serial Port)"中提取"COM1"）
        String systemPortName = portName.split(" ")[0];
        serialPort = SerialPort.getCommPort(systemPortName);
        serialPort.setBaudRate(baudRate);
        serialPort.setComPortTimeouts(SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 1000, 0);

        boolean success = serialPort.openPort();
        if (success) {
            logger.info("串口连接成功：{}", systemPortName);
        } else {
            logger.error("串口连接失败：{}", systemPortName);
        }
        return success;
    }

    // 发送数据到设备
    public void sendData(String data) {
        if (isConnected()) {
            serialPort.writeBytes(data.getBytes(), data.length());
            logger.info("发送数据：{}", data);
        }
    }

    // 读取设备数据（异步）
    public void startListening() {
        new Thread(() -> {
            byte[] buffer = new byte[1024];
            while (isConnected()) {
                int bytesRead = serialPort.readBytes(buffer, buffer.length);
                if (bytesRead > 0) {
                    String data = new String(buffer, 0, bytesRead);
                    detectionView.appendResult("设备数据：" + data);
                    logger.info("接收数据：{}", data);
                }
            }
        }).start();
    }

    // 断开连接
    public void disconnect() {
        if (isConnected()) {
            serialPort.closePort();
            logger.info("串口已断开");
        }
    }

    public boolean isConnected() {
        return serialPort != null && serialPort.isOpen();
    }
}