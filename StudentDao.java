package org.jsp.dao;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;
import org.jsp.Exception.BirthCertificateNotFoundException;
import org.jsp.Exception.CertificateNotFoundException;
import org.jsp.Exception.StudentNotFoundException;
import org.jsp.dto.BirthCertificate;
import org.jsp.dto.Student;
public class StudentDao {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("first");
  	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();	
	public void addStudent(Student student) {
		et.begin();
		em.persist(student);
		et.commit();
	}
	public void addBirthCertificate(BirthCertificate certificate) {
		et.begin();
		em.persist(certificate);
		et.commit();	
	}
	public void findBirthCertificate(int sId) {
		Student student=em.find(Student.class,sId);
		if(student!=null)
			student.getBc().printCertificate();
		else
			throw new BirthCertificateNotFoundException();		
	}	
	public void findStudent(int cId) {
		 BirthCertificate certificate=em.find(BirthCertificate.class,cId);
		if(certificate!=null) {
			System.out.println("Student");
			certificate.getStudent().printStudent();
		}			
		else
			throw new StudentNotFoundException();		
	}	
	public void setNewCertificate(int sId,BirthCertificate newCertificate) {
		Student student=em.find(Student.class, sId);
		BirthCertificate exCertificate=student.getBc();
		et.begin();
		student.setBc(null);
		exCertificate.setStudent(null);
		student.setBc(newCertificate);
		newCertificate.setStudent(student);
		et.commit();
	}	
	public void updateStudentName(int sId,String newName) {
		Student student=em.find(Student.class,sId);
		if(student!=null) {
			et.begin();
			student.setName(newName);
			et.commit();			
			/*
			 * BirthCertificate certificate=em.find(BirthCertificate.class,sId);
			 * Student student=certificate.getStudent();
			 * student.setName(newName);
			 */
		}
		else
			throw new StudentNotFoundException();	
	}	
	public void updateBirthDate(int sId,String newBirthDate) {
		Student student=em.find(Student.class,sId);
		if(student!=null) {
		BirthCertificate certificate=student.getBc();
		certificate.setBirthDate(newBirthDate);
		et.begin();
		et.commit();
		}
		else
			throw new StudentNotFoundException();	
	}
	public void findAll() {
		String query="SELECT st FROM Student st";
		Query q = em.createQuery(query);	 
		List<Student> li=q.getResultList();  
		for(Student st : li) {
			st.printStudent();
			 if (st.getBc() != null) {
		            st.getBc().printCertificate();
		        }
			System.out.println("===============================================");	
		}
	}
	public void removeStudent(int sId) {
		Student student=em.find(Student.class,sId);
		if(student!=null) {
		BirthCertificate certificate=student.getBc();
		student.setBc(null);
		certificate.setStudent(null);
		 et.begin();
		 em.remove(student);
		 et.commit();		
	}
		else
			throw new StudentNotFoundException();
	}
	public void removeCertificateAndStudent(int cId) {
		 BirthCertificate certificate=em.find(BirthCertificate.class,cId);
			if(certificate!=null) {
				Student student=certificate.getStudent();
				student.setBc(null);
				certificate.setStudent(null);
				et.begin();
				em.remove(student);
				et.commit();			
			}
			else
				throw new CertificateNotFoundException();	
	}
}