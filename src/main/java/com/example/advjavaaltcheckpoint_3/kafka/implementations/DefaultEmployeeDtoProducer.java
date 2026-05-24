package com.example.advjavaaltcheckpoint_3.kafka.implementations;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.kafka.EmployeeDtoProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Component
@RequiredArgsConstructor
public class DefaultEmployeeDtoProducer implements EmployeeDtoProducer {
    private final KafkaTemplate<String, EmployeeDto> kafkaTemplate;

    @Value("${spring.kafka.topic.employee-data.topic-id}")
    private String topicId;

    @Override
    public void sendMessage(EmployeeDto data) {
        try {
            kafkaTemplate.send(topicId, data).get(10, TimeUnit.SECONDS);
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