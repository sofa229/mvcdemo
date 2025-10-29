package sk.ukf.mvcdemo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import sk.ukf.mvcdemo.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}

