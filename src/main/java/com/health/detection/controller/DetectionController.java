package com.health.detection.controller;

import com.health.detection.model.DetectionResult;
import com.health.detection.view.DetectionView;
import com.health.detection.util.LogUtil;
import org.slf4j.Logger;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class DetectionController {
    private static final Logger logger = LogUtil.getLogger(DetectionController.class);
    private final DetectionView detectionView;
    private final SerialController serialController;
    private ScheduledExecutorService detector;

    public DetectionController(DetectionView view, SerialController serialController) {
        this.detectionView = view;
        this.serialController = serialController;
    }

    // 开始检测（定时发送检测指令）
    public void startDetection() {
        detectionView.appendResult("开始检测...");
        serialController.startListening(); // 启动数据监听

        detector = Executors.newSingleThreadScheduledExecutor();
        detector.scheduleAtFixedRate(() -> {
            serialController.sendData("DETECT"); // 发送检测指令
            // 模拟生成检测结果（实际应根据设备返回数据解析）
            DetectionResult result = new DetectionResult(
                    "心率",
                    60 + (int)(Math.random() * 20),
                    "正常",
                    java.time.LocalDateTime.now()
            );
            detectionView.appendResult(result.toString());
        }, 0, 3, TimeUnit.SECONDS); // 每3秒检测一次

        logger.info("检测流程启动");
    }

    // 停止检测
    public void stopDetection() {
        if (detector != null) {
            detector.shutdown();
            detectionView.appendResult("检测已停止");
            logger.info("检测流程停止");
        }
    }
}