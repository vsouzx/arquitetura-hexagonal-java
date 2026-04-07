package br.com.souzadev.hexagonal.adapter.out.persistence;

import br.com.souzadev.hexagonal.adapter.out.persistence.model.EmployeeEntity;
import br.com.souzadev.hexagonal.adapter.out.persistence.repository.IEmployeeRepository;
import br.com.souzadev.hexagonal.application.ports.in.CreateEmployeeCommand;
import br.com.souzadev.hexagonal.application.ports.out.CreateEmployeePort;
import br.com.souzadev.hexagonal.infra.stereotype.Adapter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Adapter
@Slf4j
@RequiredArgsConstructor
public class EmployeeAdapter implements CreateEmployeePort {

    private final IEmployeeRepository employeeRepository;

    @Override
    public void createEmployee(CreateEmployeeCommand command) {
        employeeRepository.save(EmployeeEntity.builder()
                .name(command.employeeName())
                .managerName(command.managerName())
                .admissionDate(command.admissionDate())
                .goal(EmployeeEntity.Goal.builder()
                        .identifier(command.goal().identifier())
                        .description(command.goal().description())
                        .build())
                .assessment(EmployeeEntity.Assessment.builder()
                        .identifier(command.assessment().identifier())
                        .description(command.assessment().description())
                        .build())
                .build());
    }

}
