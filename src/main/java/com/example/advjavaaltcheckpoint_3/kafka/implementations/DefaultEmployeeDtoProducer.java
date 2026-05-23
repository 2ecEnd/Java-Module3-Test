package com.example.advjavaaltcheckpoint_3.kafka.implementations;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.kafka.EmployeeDtoProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DefaultEmployeeDtoProducer implements EmployeeDtoProducer {
    private final KafkaTemplate<String, EmployeeDto> kafkaTemplate;

    @Value("${spring.kafka.topic.employee-data.topic-id}")
    private String topicId;

    @Override
    public void sendMessage(EmployeeDto data) {
        kafkaTemplate.send(topicId, data);
    }
}