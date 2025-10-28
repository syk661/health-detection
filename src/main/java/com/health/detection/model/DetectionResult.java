package com.health.detection.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record DetectionResult(
        String type,       // 检测类型（如心率、血压）
        double value,      // 检测值
        String status,     // 状态（正常/异常）
        LocalDateTime time // 检测时间
) {
    @Override
    public String toString() {
        return type + "：" + value + "，状态：" + status + "，时间：" +
                time.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}