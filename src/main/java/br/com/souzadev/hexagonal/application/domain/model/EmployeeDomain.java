package br.com.souzadev.hexagonal.application.domain.model;

import java.time.LocalDate;

public record EmployeeDomain(Integer identifier,
                             String employeeName,
                             String managerName,
                             LocalDate admissionDate,
                             Goal goal,
                             Assessment assessment) {

    public record Goal(Integer identifier,
                       String description) {
    }

    public record Assessment(Integer identifier,
                             String description) {
    }
}

