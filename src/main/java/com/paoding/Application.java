package com.paoding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Web 服务入口：启动内嵌 Tomcat，默认端口 8080。
 *
 * <pre>
 *   mvn spring-boot:run
 *   # 或打包后运行
 *   mvn package && java -jar target/paodingtest-1.0.0.jar
 * </pre>
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}