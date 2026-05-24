package com.example.advjavaaltcheckpoint_3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.http.client.autoconfigure.metrics.HttpClientMetricsAutoConfiguration;
import org.springframework.boot.jdbc.autoconfigure.metrics.DataSourcePoolMetricsAutoConfiguration;
import org.springframework.boot.micrometer.metrics.autoconfigure.CompositeMeterRegistryAutoConfiguration;
import org.springframework.boot.micrometer.metrics.autoconfigure.jvm.JvmMetricsAutoConfiguration;
import org.springframework.boot.micrometer.metrics.autoconfigure.logging.logback.LogbackMetricsAutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(exclude = {
        CompositeMeterRegistryAutoConfiguration.class,
        JvmMetricsAutoConfiguration.class
})
@EnableFeignClients
@EnableScheduling
public class AdvJavaAltCheckpoint3Application {

    public static void main(String[] args) {
        SpringApplication.run(AdvJavaAltCheckpoint3Application.class, args);
    }

}
