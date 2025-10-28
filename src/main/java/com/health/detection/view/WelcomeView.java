package com.health.detection.view;

import com.health.detection.util.LogUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.slf4j.Logger;

import java.io.IOException;

public class WelcomeView {
    private static final Logger logger = LogUtil.getLogger(WelcomeView.class);

    @FXML
    private void enterDetection(ActionEvent event) throws IOException {
        // 切换到检测界面
        FXMLLoader loader = new FXMLLoader(getClass().getResource("../../../../../resources/DetectionView.fxml"));
        Scene scene = new Scene(loader.load(), 800, 600);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        logger.info("进入检测界面");
    }
}