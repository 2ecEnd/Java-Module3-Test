package com.example.advjavaaltcheckpoint_3.components;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeDto;
import com.example.advjavaaltcheckpoint_3.entities.Outbox;
import com.example.advjavaaltcheckpoint_3.kafka.EmployeeDtoProducer;
import com.example.advjavaaltcheckpoint_3.repositories.OutboxRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(
        value = "scheduled.rate.outbox.enabled",
        havingValue = "true"
)
@Slf4j
public class OutboxScheduler {
    private final EmployeeDtoProducer employeeDtoProducer;
    private final OutboxRepository outboxRepository;
    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    @Scheduled(cron = "${scheduled.rate.outbox.cron}")
    public void sendKafkaMessage() {
        log.info("Outbox started");
        PageRequest pageRequest = PageRequest.ofSize(10);
        Page<Outbox> messages = outboxRepository.findAll(pageRequest);

        messages.forEach(message -> {
            try {
                if (message.getPayloadType().equals(EmployeeDto.class.getSimpleName())) {
                    EmployeeDto employeeDto = objectMapper.readValue(message.getPayload(), EmployeeDto.class);
                    employeeDtoProducer.sendMessage(employeeDto);
                }

                outboxRepository.delete(message);
            } catch (RuntimeException e) {
                log.error("Failed to send outbox message id={}", message.getId(), e);
            } catch (JsonProcessingException e) {
                log.error("Failed to map String to JSON", e);
            }
        });
        log.info("Outbox finished");
    }
}