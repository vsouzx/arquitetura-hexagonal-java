package br.com.souzadev.hexagonal.adapter.in.web;

import br.com.souzadev.hexagonal.adapter.in.web.dto.CreateEmployeeRequestDTO;
import br.com.souzadev.hexagonal.application.ports.in.AssessementCommand;
import br.com.souzadev.hexagonal.application.ports.in.CreateEmployeeCommand;
import br.com.souzadev.hexagonal.application.ports.in.CreateEmployeeUsecase;
import br.com.souzadev.hexagonal.application.ports.in.GoalCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class EmployeeControllerImpl implements EmployeeController {

    private final CreateEmployeeUsecase createEmployeeUsecase;

    @Override
    public void createEmployee(CreateEmployeeRequestDTO request) {

        var command = new CreateEmployeeCommand(
                request.getEmployeeName(),
                request.getManagerName(),
                request.getAdmissionDate(),
                new GoalCommand(request.getGoal().getIdentifier(), request.getGoal().getDescription()),
                new AssessementCommand(request.getAssessment().getIdentifier(), request.getAssessment().getDescription())
        );

        createEmployeeUsecase.createEmployee(command);
    }
}
