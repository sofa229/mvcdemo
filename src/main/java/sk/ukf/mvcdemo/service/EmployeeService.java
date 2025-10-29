package sk.ukf.mvcdemo.service;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import sk.ukf.mvcdemo.entity.Employee;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(int id);

    Employee findById(Long id);

    Employee save(Employee employee);

    void deleteById(int id);

    @Transactional
    void deleteById(Long id);
}
