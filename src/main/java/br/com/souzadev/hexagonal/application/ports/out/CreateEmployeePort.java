package br.com.souzadev.hexagonal.application.ports.out;


import br.com.souzadev.hexagonal.application.ports.in.CreateEmployeeCommand;

public interface CreateEmployeePort {

    void createEmployee(CreateEmployeeCommand command);
}
