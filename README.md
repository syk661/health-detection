# 健康检测系统
基于JavaFX和jSerialComm的串口设备健康检测工具，支持设备连接、数据采集和检测结果展示。

## 环境要求
- JDK 21+
- Maven 3.6+

## 启动方式
1. 克隆项目：`git clone <仓库地址>`
2. 进入项目目录：`cd health-detection`
3. 运行：`mvn clean javafx:run`

## 功能说明
- 串口设备自动扫描与连接
- 定时发送检测指令并接收数据
- 实时展示检测结果（心率、血压等）