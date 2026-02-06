package com.employeeapp.repo;

import com.employeeapp.dto.DeptEmpResponse;
import com.employeeapp.entities.Department;
import com.employeeapp.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
//	@Query("SELECT DISTINCT e FROM Department d JOIN FETCH d.employees")
//	List<Department> findAll();
//
//	@Query("select new com.employeeapp.dto.DeptEmpResponse(e.name, e.salary, d.dname) from Department d inner join d.employees e")
//	List<DeptEmpResponse> deptEmployeeData();

	@Query("SELECT DISTINCT e FROM Employee e JOIN FETCH  e.department")
	List<Employee> findAll();
}
