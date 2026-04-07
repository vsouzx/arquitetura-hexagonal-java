package br.com.souzadev.hexagonal.application.ports.in;

import java.time.LocalDate;

public record CreateEmployeeCommand(String employeeName,
                                    String managerName,
                                    LocalDate admissionDate,
                                    GoalCommand goal,
                                    AssessementCommand assessment) {
}
