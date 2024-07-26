#!/bin/bash

# 设置变量
JAR_PATH="/opt/crm/backend/yudao-server.jar" # 替换为你的 Spring Boot JAR 包的实际路径
CONFIG_DIR="/opt/crm/backend/"
LOG_DIR="/opt/crm/logs"
APP_NAME="crm-app"
MIN_HEAP_SIZE="512m" # 最小内存 
MAX_HEAP_SIZE="2048m" # 最大内存

# 创建日志目录
sudo mkdir -p $LOG_DIR
sudo chown -R $USER:$USER $LOG_DIR

# 创建配置文件目录
sudo mkdir -p $CONFIG_DIR
sudo chown -R $USER:$USER $CONFIG_DIR

# 创建 systemd 服务文件
sudo tee /etc/systemd/system/$APP_NAME.service > /dev/null <<EOF
[Unit]
Description=crm  app is Spring Boot Application
After=syslog.target

[Service]
User=$USER
ExecStart=/usr/bin/java -Xms$MIN_HEAP_SIZE -Xmx$MAX_HEAP_SIZE -jar $JAR_PATH
SuccessExitStatus=143
StandardOutput=journal
StandardError=journal
SyslogIdentifier=$APP_NAME

[Install]
WantedBy=multi-user.target
EOF

# 重新加载 systemd 管理器配置
sudo systemctl daemon-reload

# 启动 Spring Boot 应用程序并设置开机启动
sudo systemctl start $APP_NAME
sudo systemctl enable $APP_NAME

# 显示服务状态
sudo systemctl status $APP_NAME

echo "Spring Boot application is running in the background."