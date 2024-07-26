#!/bin/bash

# 更新软件包列表
sudo apt update

# 检查并安装 Nginx
if ! nginx -v > /dev/null 2>&1; then
    echo "Installing Nginx..."
    sudo apt install nginx -y
    sudo systemctl start nginx
    sudo systemctl enable nginx
    echo "Nginx installed successfully."
else
    echo "Nginx is already installed."
fi

# 检查并安装 Redis
if ! redis-server -v > /dev/null 2>&1; then
    echo "Installing Redis..."
    sudo apt install redis-server -y
    sudo systemctl start redis-server
    sudo systemctl enable redis-server
    sudo sed -i "s/^# requirepass .*/requirepass 123456/" /etc/redis/redis.conf
    sudo systemctl restart redis-server
    echo "Redis installed and configured successfully."
else
    echo "Redis is already installed."
fi

# 检查并卸载其他版本的 JDK
if java -version > /dev/null 2>&1; then
    echo "Removing other versions of JDK..."
    sudo apt purge -y openjdk-* || echo "No other JDK versions found."
    sudo apt autoremove -y
    echo "Other JDK versions removed."
fi

# 安装 JDK 17
if ! java -version 2>&1 | grep "17" > /dev/null; then
    echo "Installing JDK 17..."
    sudo apt install openjdk-17-jdk -y
    echo "export JAVA_HOME=$(dirname $(dirname $(readlink -f $(which javac))))" >> ~/.bashrc
    echo "export PATH=\$JAVA_HOME/bin:\$PATH" >> ~/.bashrc
    source ~/.bashrc
    echo "JDK 17 installed and configured successfully."
else
    echo "JDK 17 is already installed."
fi

# 检查并安装 MySQL 8
if ! mysql --version > /dev/null 2>&1; then
    echo "Installing MySQL 8..."
    sudo apt install mysql-server -y
    sudo systemctl start mysql
    sudo systemctl enable mysql

    # 设置 MySQL root 用户密码并创建 crm 用户
    sudo mysql -e "ALTER USER 'root'@'localhost' IDENTIFIED WITH 'mysql_native_password' BY 'rootpassword'; FLUSH PRIVILEGES;"
    sudo mysql -u root -prootpassword -e "CREATE USER 'crm'@'%' IDENTIFIED BY 'Crm@123456';"
    sudo mysql -u root -prootpassword -e "GRANT ALL PRIVILEGES ON *.* TO 'crm'@'%'; FLUSH PRIVILEGES;"

    # 启用远程访问
    sudo sed -i "s/bind-address.*/bind-address = 0.0.0.0/" /etc/mysql/mysql.conf.d/mysqld.cnf
    sudo systemctl restart mysql

    echo "MySQL 8 installed and configured successfully."
else
    echo "MySQL 8 is already installed."
fi

# 配置防火墙
echo "Configuring firewall..."
sudo ufw allow 'Nginx Full'
sudo ufw allow 6379/tcp  # Redis
sudo ufw allow 3306/tcp  # MySQL
sudo ufw reload

# 检查安装状态
echo "Verifying installations..."
nginx -v && echo "Nginx is installed."
redis-server -v && echo "Redis is installed."
java -version && echo "JDK 17 is installed."
mysql --version && echo "MySQL 8 is installed."

echo "All components have been installed and configured."
