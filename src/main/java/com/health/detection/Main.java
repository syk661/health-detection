package com.health.detection;

import com.health.detection.util.LogUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.slf4j.Logger;

import java.io.IOException;

public class Main extends Application {
    private static final Logger logger = LogUtil.getLogger(Main.class);

    @Override
    public void start(Stage stage) throws IOException {
        // 加载欢迎界面：直接从 resources 根目录加载
        java.net.URL fxmlUrl = Main.class.getResource("/WelcomeView.fxml");
        if (fxmlUrl == null) {
            logger.error("FXML 文件未找到！检查路径：/WelcomeView.fxml");
            throw new IOException("FXML 加载失败");
        }
        logger.info("FXML 加载成功：" + fxmlUrl);

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        stage.setTitle("健康检测系统");
        stage.setScene(scene);
        stage.show();
        logger.info("程序启动成功");
    }

    public static void main(String[] args) {
        launch();
    }
}