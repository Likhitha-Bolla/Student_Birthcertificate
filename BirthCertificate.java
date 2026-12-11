package org.jsp.dto;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class BirthCertificate {
	@Id
	private int cId;
	private String birthTime;
	private String birthDate;	
	private String location;
	
	@OneToOne(mappedBy="certificate")
	private Student student;
	
	public Student getStudent() {
		return student;
	}
	
	public void setStudent(Student student) {
		this.student=student;
	}
	
	public int getcId() {
		return cId;
	}
	public void setcId(int cId) {
		this.cId = cId;
	}
	public String getBirthTime() {
		return birthTime;
	}
	public void setBirthTime(String birthTime) {
		this.birthTime = birthTime;
	}
	public String getBirthDate() {
		return birthDate;
	}
	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}

	public void printCertificate() {
		System.out.println("Certificate");
		System.out.println(this.cId);
		System.out.println(this.birthTime);
		System.out.println(this.birthDate);
		System.out.println(this.location);
		
		
	}
	
	
	
	

}