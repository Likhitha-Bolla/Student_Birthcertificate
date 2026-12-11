package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity

public class Student {
	 
	@Id
	private int sId;
	private String name;
	private int age;
	private String email;
	private String gender;
	
	@OneToOne(cascade=CascadeType.ALL,orphanRemoval=true)
	
	private BirthCertificate certificate;
	
	public BirthCertificate getBc() {
		return certificate ;
	}

	public void setBc(BirthCertificate bc) {
		this.certificate = bc;
	}

	public int getsId() {
		return sId;
	}

	public void setsId(int sId) {
		this.sId = sId;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void printStudent() {
		System.out.println("Student Id : " + this.sId);
		System.out.println("Name : " + this.name);
		System.out.println("Age : " + this.age);
		System.out.println("Email Id : " + this.email);
		System.out.println("Gender: " + this.gender);
		
	}

	
	
	
	
	
	

}