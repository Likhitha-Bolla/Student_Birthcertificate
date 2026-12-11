package org.jsp.dao;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import org.jsp.Exception.DepartmentNotFoundException;
import org.jsp.Exception.EmployeeNotFoundException;
import org.jsp.dto.Department;
import org.jsp.dto.Employee;
public class Departmentdao {
	EntityManagerFactory factory=Persistence.createEntityManagerFactory("first");
	EntityManager em=factory.createEntityManager();
	EntityTransaction tran=em.getTransaction();	
	public void addEntity(Department department) {		
		tran.begin();
		em.persist(department);
	    tran.commit();
	}
	public void findEmployees(int deptId) {
		Department dept=em.find(Department.class,deptId);
		if(dept!=null) {
			List<Employee> list=dept.getEmployeeList();
			System.out.println("======="+dept.getDeptName()+"DEPARTMENT======");
			for(Employee e:list) {
				e.printEmployee();
			}			
		}
		else
			throw new DepartmentNotFoundException();
	}
	public void removeEmployee(int deptId,int empId) {
		Department dept=em.find(Department.class,deptId);
		if(dept!=null) {
			List<Employee> list =dept.getEmployeeList();
			Employee emp=null;
			for(Employee e:list) {
				if(e.getEmpId()==empId) {
					emp=e;
					break;
				}
			}
			if(emp!=null) {
				tran.begin();
				dept.getEmployeeList().remove(emp);
				emp.printEmployee();
				tran.commit();
			}
			else
				throw new EmployeeNotFoundException();
		}
		else
			throw new DepartmentNotFoundException();
	}
	public void updateEmployeeDesignation(int deptId,int empId,String newDesg) {
		Department dept=em.find(Department.class,deptId);
		if(dept!=null) {
			List<Employee>list=dept.getEmployeeList();
			Employee emp=null;
			boolean flag=true;
			for(Employee e:list) {
				if(e.getEmpId()==empId) {
					emp=e;
					
					flag=false;
					break;					
				}
			}
			tran.begin();
			emp.setDesignation(newDesg);
			tran.commit();
			
			if(flag)
				throw new EmployeeNotFoundException();			
		}
		else
			throw new DepartmentNotFoundException();
	}
}
