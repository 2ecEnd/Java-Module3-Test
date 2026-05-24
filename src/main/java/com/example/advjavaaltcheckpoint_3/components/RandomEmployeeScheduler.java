package com.example.advjavaaltcheckpoint_3.components;

import com.example.advjavaaltcheckpoint_3.dto.employee.EmployeeCreateRequest;
import com.example.advjavaaltcheckpoint_3.dto.random_user.RandomUserResponse;
import com.example.advjavaaltcheckpoint_3.feign.RandomEmployeeFeign;
import com.example.advjavaaltcheckpoint_3.mappers.EmployeeMapper;
import com.example.advjavaaltcheckpoint_3.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(
        value = "scheduled.rate.random-user.enabled",
        havingValue = "true"
)
@Slf4j
public class RandomEmployeeScheduler {
    private final EmployeeService employeeService;
    private final RandomEmployeeFeign randomEmployeeFeign;
    private final EmployeeMapper employeeMapper;

    @Scheduled(cron = "${scheduled.rate.random-user.cron}")
    public void createNewEmployee() {
        log.info("Employee creating started");
        RandomUserResponse randomEmployeeDto = randomEmployeeFeign.getRandomUser();
        EmployeeCreateRequest employeeCreateRequest = employeeMapper.randomUserToCreateRequest(
                randomEmployeeDto.getResults().get(0)
        );
        employeeService.createEmployee(employeeCreateRequest);
        log.info("Employee created");
    }
}