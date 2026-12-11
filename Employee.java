package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import org.hibernate.annotations.ManyToAny;

@Entity
public class Employee {
	@Id
	private int empId;
	private String name;
	private int age;
	private String emailId;
	private String designation;
	
	
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public void printEmployee() {
		System.out.println("Employee Id : " + this.empId);
		System.out.println("Name : " + this.name);
		System.out.println("Age : " + this.age);
		System.out.println("Email Id : " + this.emailId);
		System.out.println("Designation: " + this.designation);
		
	}
}
