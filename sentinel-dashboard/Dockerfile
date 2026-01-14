# 使用OpenJDK 17作为基础镜像
FROM anolis-registry.cn-zhangjiakou.cr.aliyuncs.com/openanolis/openjdk:17-8.6

# 设置工作目录
WORKDIR /app

# 设置环境变量
ENV TZ=Asia/Shanghai
ENV LANG=zh_CN.UTF-8
ENV LC_ALL=zh_CN.UTF-8
ENV JAVA_TOOL_OPTIONS="-Dfile.encoding=UTF-8 \
    -Dsun.jnu.encoding=UTF-8 \
    -Dserver.port=8080 \
    -Dcsp.sentinel.dashboard.server=127.0.0.1:8080 \
    -Dsentinel.nacos.serverAddr=192.168.3.102:8848 \
    -Dsentinel.nacos.username=nacos \
    -Dsentinel.nacos.password=qmw2024 \
    -Dsentinel.nacos.namespace=hxy-sentinel"

# 将对应的 JAR 包复制到容器中
COPY target/sentinel-dashboard.jar /app/sentinel-dashboard.jar

EXPOSE 8080

# 使用 Java 启动服务
ENTRYPOINT ["java", "-jar", "sentinel-dashboard.jar"]

