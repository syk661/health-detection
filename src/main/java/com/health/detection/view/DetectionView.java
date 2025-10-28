package com.health.detection.view;

import com.health.detection.controller.DetectionController;
import com.health.detection.controller.SerialController;
import com.health.detection.util.LogUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import org.slf4j.Logger;

public class DetectionView {
    private static final Logger logger = LogUtil.getLogger(DetectionView.class);
    private final SerialController serialController = new SerialController(this);
    private final DetectionController detectionController = new DetectionController(this, serialController);

    @FXML
    private ComboBox<String> portComboBox;
    @FXML
    private TextArea resultArea;
    @FXML
    private Button stopDetectionBtn;

    @FXML
    public void initialize() {
        refreshPorts(); // 初始化时刷新串口列表
    }

    @FXML
    private void refreshPorts() {
        portComboBox.getItems().clear();
        portComboBox.getItems().addAll(serialController.listAvailablePorts());
        logger.info("刷新串口列表完成");
    }

    @FXML
    private void connectDevice() {
        String portName = portComboBox.getValue();
        if (portName == null) {
            appendResult("请选择串口");
            return;
        }
        boolean isConnected = serialController.connect(portName, 9600); // 波特率9600
        appendResult(isConnected ? "设备连接成功" : "设备连接失败");
    }

    @FXML
    private void startDetection() {
        if (!serialController.isConnected()) {
            appendResult("请先连接设备");
            return;
        }
        detectionController.startDetection();
        stopDetectionBtn.setDisable(false);
    }

    @FXML
    private void stopDetection() {
        detectionController.stopDetection();
        stopDetectionBtn.setDisable(true);
    }

    // 向结果区域追加文本
    public void appendResult(String text) {
        resultArea.appendText("[" + java.time.LocalTime.now() + "] " + text + "\n");
    }
}