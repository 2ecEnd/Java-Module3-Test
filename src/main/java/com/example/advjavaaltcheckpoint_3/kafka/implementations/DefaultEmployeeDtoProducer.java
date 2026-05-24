package com.example.advjavaaltcheckpoint_3.kafka.implementations;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.kafka.EmployeeDtoProducer;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Component
public class DefaultEmployeeDtoProducer implements EmployeeDtoProducer {
    private final KafkaTemplate<String, EmployeeDto> kafkaTemplate;

    private final MeterRegistry meterRegistry;
    private final Counter requestsTotal;
    private final Timer requestTimer;

    @Value("${spring.kafka.topic.employee-data.topic-id}")
    private String topicId;

    public DefaultEmployeeDtoProducer(
            KafkaTemplate<String, EmployeeDto> kafkaTemplate,
            MeterRegistry meterRegistry
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.meterRegistry = meterRegistry;

        requestsTotal = Counter.builder("kafka_requests_seconds_count")
                .description("Total number of created orders")
                .register(meterRegistry);

        requestTimer = Timer.builder("kafka_requests")
                .description("Processing time of sending Kafka messages")
                .percentilePrecision(2)
                .serviceLevelObjectives(
                        Duration.ofMillis(1),
                        Duration.ofMillis(5),
                        Duration.ofMillis(10),
                        Duration.ofMillis(50),
                        Duration.ofMillis(100),
                        Duration.ofMillis(500),
                        Duration.ofMillis(1000),
                        Duration.ofMillis(5000)
                )
                .distributionStatisticExpiry(Duration.ofMinutes(15))
                .register(meterRegistry);
    }

    @Override
    public void sendMessage(EmployeeDto data) {
        try {
            Timer.Sample sample = Timer.start(meterRegistry);
            kafkaTemplate.send(topicId, data).get(10, TimeUnit.SECONDS);
            sample.stop(requestTimer);

            requestsTotal.increment();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Kafka send interrupted", e);
        } catch (TimeoutException e) {
            throw new RuntimeException("Kafka send timeout", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("Kafka send failed", e.getCause());
        }
    }
}