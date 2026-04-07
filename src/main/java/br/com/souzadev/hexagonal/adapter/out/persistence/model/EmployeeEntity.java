package br.com.souzadev.hexagonal.adapter.out.persistence.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document("employees")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeEntity {

    @Id
    private String identifier;
    private String name;
    private String managerName;
    private LocalDate admissionDate;
    private Goal goal;
    private Assessment assessment;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class Goal {
        private Integer identifier;
        private String description;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class Assessment {
        private Integer identifier;
        private String description;
    }
}

