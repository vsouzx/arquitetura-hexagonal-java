package br.com.souzadev.hexagonal.adapter.in.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateEmployeeRequestDTO {

    @NotBlank
    private String employeeName;
    @NotBlank
    private String managerName;
    @NotNull
    private LocalDate admissionDate;
    private GoalDTO goal;
    private AssessmentDTO assessment;

}
