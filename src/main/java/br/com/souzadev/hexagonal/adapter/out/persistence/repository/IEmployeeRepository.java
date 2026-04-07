package br.com.souzadev.hexagonal.adapter.out.persistence.repository;


import br.com.souzadev.hexagonal.adapter.out.persistence.model.EmployeeEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IEmployeeRepository extends MongoRepository<EmployeeEntity, Integer> {
}
