package br.com.souzadev.hexagonal.application.domain.service;

import br.com.souzadev.hexagonal.application.ports.in.CreateEmployeeCommand;
import br.com.souzadev.hexagonal.application.ports.in.CreateEmployeeUsecase;
import br.com.souzadev.hexagonal.application.ports.out.CreateEmployeePort;
import br.com.souzadev.hexagonal.infra.stereotype.Usecase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Usecase
@Slf4j
@RequiredArgsConstructor
public class CreateEmployeeService implements CreateEmployeeUsecase {

    private final CreateEmployeePort createEmployeePort;

    public void createEmployee(CreateEmployeeCommand command){
        createEmployeePort.createEmployee(command);
    }
}
