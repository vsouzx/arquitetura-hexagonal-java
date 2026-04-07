package br.com.souzadev.hexagonal.adapter.in.web;

import br.com.souzadev.hexagonal.adapter.in.web.dto.CreateEmployeeRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/v1/employee")
public interface EmployeeController {

    @PostMapping
    @ResponseStatus(value = HttpStatus.CREATED)
    void createEmployee(@Valid @RequestBody CreateEmployeeRequestDTO request);

}
