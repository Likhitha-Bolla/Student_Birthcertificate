package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.Departmentdao;
import org.jsp.dto.Department;
import org.jsp.dto.Employee;

public class DepartmentController {

    public static void main(String[] args) {

        Departmentdao dao = new Departmentdao();

//        Employee e1 = new Employee();
//        e1.setEmpId(1001);
//        e1.setName("likki");
//        e1.setAge(22);
//        e1.setEmailId("likki@1234");
//        e1.setDesignation("software");
//
//        Employee e2 = new Employee();
//        e2.setEmpId(1002);
//        e2.setName("madhuri");
//        e2.setAge(22);
//        e2.setEmailId("madhuri@1234");
//        e2.setDesignation("python developer");
//
//        Employee e3 = new Employee();
//        e3.setEmpId(1003);
//        e3.setName("ramya");
//        e3.setAge(20);
//        e3.setEmailId("ramya@1234");
//        e3.setDesignation("software developer");

//        List<Employee> list = new ArrayList<Employee>();
//
//        list.add(e1);
//        list.add(e2);
//        list.add(e3);

//        Department d1 = new Department();
//
//        d1.setDeptId(12122);
//        d1.setDeptName("CSE");
//        d1.setLocation("Hyderabad");
//        d1.setList(list);
//
//        dao.addEntity(d1);
//        dao.findEmployees(12122);
        dao.removeEmployee(12122, 1003);
//        dao.updateEmployeeDesignation(12122, 1002, "ReactDeveloper");
        
    }
}
