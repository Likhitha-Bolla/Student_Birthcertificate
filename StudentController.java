package org.jsp.controller;


import org.jsp.dao.StudentDao;
import org.jsp.dto.BirthCertificate;
import org.jsp.dto.Student;

public class StudentController {
public static void main(String[] args) {
		
		StudentDao dao=new StudentDao();
 
		Student s1=new Student();
		
		s1.setsId(103);
		s1.setName("ram");
		s1.setAge(21);
		s1.setEmail("ram@1234");
		s1.setGender("M");
		
		
		BirthCertificate bc=new BirthCertificate();
		
		bc.setcId(1010);
		bc.setBirthDate("24/11/2004");
		bc.setBirthTime("5:30 am");
		bc.setLocation("Sathupally");
		bc.setStudent(s1);
		
		
		BirthCertificate bc1=new BirthCertificate();
		bc1.setcId(4444);
		bc1.setBirthDate("24/11/2005");
		bc1.setBirthTime("5:30 pm");
		bc1.setLocation("hyderabad");
		
//		bc1.setStudent(null);
		//setting certificate to student
		s1.setBc(bc);
		
		//setting student to certificate
		
//		bc1.setStudent(s1);
		
//		dao.addStudent(s1);
//		dao.addBirthCertificate(bc);
		dao.findBirthCertificate(101);
//		dao.findStudent(1111);
//		dao.setNewCertificate(101, bc1);
//		dao.updateStudentName(101, "ammu");
//		dao.updateBirthDate(101, "01/01/2007");
//		dao.findAll();
//		dao.removeStudent(101);
//		dao.removeCertificateAndStudent(4444);
}


}