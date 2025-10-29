package org.dao;

import java.sql.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.entity.StudentDetails;

public class StudentDAO {
	
	
	public static void insertStudentDetails() {

		/* 1. Load the Persistence.xml file */
		EntityManagerFactory eManagerFactory =
		Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		/* 2. Establishing the Connection and 3. Creating the Platform */
		EntityManager eManager = eManagerFactory.createEntityManager();
		
		/* To get The Object To EntityTransaction Interface we need to Use getTransaction() */
		EntityTransaction eTransaction = eManager.getTransaction();
		
		/* 4> Begin the Transaction*/
		eTransaction.begin();
		
		/* 5. Perform the Operations ..( Insertion , Update , Deletion, Selection) */
		StudentDetails studentDetails = new StudentDetails();
		studentDetails.setStudentname("swaroopa");
		studentDetails.setStudentage(45);
		studentDetails.setStudentmailid("swaroopa@gmail.com");
		studentDetails.setStudentgender("FeMale");
		studentDetails.setStudentPassword("9959");
		studentDetails.setStudentmobilenumber(9959101746l);
		studentDetails.setYearofpassout(Date.valueOf("2010-01-01"));
		studentDetails.setDateofbirth(Date.valueOf("1985-01-01"));
		studentDetails.setStream("ECE");
		studentDetails.setDegree("B-Tech");
		studentDetails.setPercentage(52.5);
		studentDetails.setAddress("Medaram");
		
		/* persist(Object entity) which is used to insert the object or save the object inside the table.
		 * It is a Non-static Method which is Present in EntityManager Interface.
		 * It is an argumented Method which takes entity class Object as an arguement..*/
		eManager.persist(studentDetails);
		System.out.println("Data Inserted Successfully Into the Databse by ORM tool..");
		
		
		/* 6. Committing the Transaction*/
		eTransaction.commit();
	}
	
	public static void main(String[] args) {
		
		insertStudentDetails();
	}
	
	
	public void updatingMailIDByUsingMobileNumberTakingHelpOfJPQL(long mobileNumber, String mailID) {

		String JPQLQueryForUpdation = 
	"update StudentDetails stuDetails set stuDetails.studentmailid = '"+mailID+"' where stuDetails.studentmobilenumber="+mobileNumber;
		
		
		EntityManagerFactory eManagerFactory = 
		Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager = eManagerFactory.createEntityManager();
		
		EntityTransaction transaction = entityManager.getTransaction();
		transaction.begin();
		
		/* Converting of JPQL query to SQL Query by Using createQuery() */
		Query query = entityManager.createQuery(JPQLQueryForUpdation);
		
		/* Sending or Transferring the Converted SQl Query(Write Opeartion Query) to the database by Using executeUpdate() */
		int rowsAffectedInDatabase = query.executeUpdate();
		
		if(rowsAffectedInDatabase !=0)
		{
			System.out.println("EmailId Updated Succesfully...");
		}
		else
		{
			System.out.println("No Data Found Sorry!!!!!");
		}
		
		// To Save The Transaction Nothing but Operation in the database....
		transaction.commit();
	}
	
	
	
	
	
	public void updateStudentPercentageByUsingStudentStream(double percentage, String stream) {

		
		String JPLQueryForUpdation = "update StudentDetails stu set stu.percentage=?1 where stu.stream=?2";
		
		EntityManagerFactory entityManagerFactory = 
				            Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		
		EntityTransaction transaction = entityManager.getTransaction();
		
		transaction.begin();
		
		/*Before Setting the values to the Position Parameter First we have to Convert the JPQL Query to SQL Query
		                       by createQuery() which is Present in EntityManager Interface....**/
		
		Query query = entityManager.createQuery(JPLQueryForUpdation);
		
		// Now It is an SQL Query... So Now Set the Values to Position parameter by setParameter()...
		query.setParameter(1, percentage);
		query.setParameter(2, stream);
		
		// Now My SQL Query is Complete..Time to Send it to the database by executeUpdate()....
		int rowsAffectedInDB = query.executeUpdate();
		
		if(rowsAffectedInDB !=0)
			System.out.println("Student Percentage Updated Succesfully...");
		else
			System.out.println("No Data Found Sorry...!!!");
		
		
		transaction.commit();
		
	}
	
	
	
	
	public void updateStudentPercentageByUsingStudentMailID(double percentage,String mailID) {

		
		String JPQLQueryForUpdate =
				"update StudentDetails stu set stu.percentage=:percentage where stu.studentmailid=:mailID";
		
		EntityManagerFactory entityManagerFactory =
		Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		
		EntityTransaction eTransaction = entityManager.getTransaction();
		
		eTransaction.begin();
		
		Query query = entityManager.createQuery(JPQLQueryForUpdate);
		
		// Now My query is an SQL Query But Incomplete So Complete by Setting the values to Named Parameter by using setParameters()...
		
		query.setParameter("percentage", percentage);
		query.setParameter("mailID", mailID);
		
		int rowsAffectedInDB = query.executeUpdate();
		if(rowsAffectedInDB !=0)
			System.out.println("Student Percentage is updated Successfully..");
		else
			System.out.println("No Data Found Sorry...!!!!!");
		
		
		// Saving the Transaction in DBase..
		eTransaction.commit();
		
		
	}
	
	
	
	public void deleteStudentDetailsByPercentage(double percentage) {

		
		String JPLQueryForDelete = "delete from StudentDetails stu where stu.percentage<:perc";
		
		EntityManagerFactory entityManagerFactory =
				Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
				
		EntityManager entityManager = entityManagerFactory.createEntityManager();
				
		EntityTransaction eTransaction = entityManager.getTransaction();
				
		eTransaction.begin();
		
		Query query = entityManager.createQuery(JPLQueryForDelete);
		
		query.setParameter("perc", percentage);
		
		int rowsAffectedInDB = query.executeUpdate();
		
		if(rowsAffectedInDB !=0)
			System.out.println("Student Details is Deleted Successfully..");
		else
			System.out.println("No Data Found To delete Sorry...!!!!!");
		
		
		// Saving the Transaction in DBase..
		eTransaction.commit();
		
	}
	
	
	public void selectStudentDetailsByUsingMobileNumber(long mobileNumber)
	{
		String JPQLQueryForSelectionOperation =
				"select student from StudentDetails student where student.studentmobilenumber=?1";
		
		EntityManagerFactory entityManagerFactory = 
		Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		
		EntityTransaction eTransaction = entityManager.getTransaction();
		eTransaction.begin();
		
		Query query = entityManager.createQuery(JPQLQueryForSelectionOperation);
		// Now My JPQL Query is Converted to SQL Query But Incomplete..
		
		query.setParameter(1, mobileNumber);
		
		try
		{
			StudentDetails studentDetails = (StudentDetails) query.getSingleResult();  // This method returns the Object Of ObjectType
			
			System.out.println("Student Name : "+studentDetails.getStudentname());
			System.out.println("Student MailID : "+studentDetails.getStudentmailid());
		}
		catch (Exception e) {
			
			System.out.println("No data Found Sorry..!!!!");
		}
	}
	
	
	
	public void selectingStudentDetailsByUsingGender(String gender)
	{
		
		String JPQLQueryForSelectOperation = 
		"select student from StudentDetails student where student.studentgender=:gender";
		
		EntityManagerFactory entityManagerFactory = 
		Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		
		EntityTransaction eTransaction = entityManager.getTransaction();
		eTransaction.begin();
		
		Query query = entityManager.createQuery(JPQLQueryForSelectOperation);
		
		query.setParameter("gender", gender);
		
		List <StudentDetails> listOfStudentDetails = query.getResultList();
		
		if(listOfStudentDetails.isEmpty())
			System.out.println("No data Found Sorry..!!!!");
		else
		{
			listOfStudentDetails.stream().forEach((studentDetails)->{
				
				System.out.println("Student Name :"+studentDetails.getStudentname());
				System.out.println("Student MailID :"+studentDetails.getStudentmailid());
				System.out.println("Student MobileNumber :"+studentDetails.getStudentmobilenumber()); 
				
			});
		}
			
	}
	
	
	public void printStudentDetailsByUsingGenderOrNameOrStreamOrDegreeOrMailID(String value)
	{
		String JPQLForSelectionOperation =
		"select student from StudentDetails student where student.studentgender=?1 or student.studentname=?2"
		+ "or student.stream=?3 or student.degree=?4 or student.studentmailid=?5";
		
		EntityManagerFactory entityManagerFactory = 
		Persistence.createEntityManagerFactory("Student_Management_System_By_Using_Hibernate");
		
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		
		EntityTransaction eTransaction = entityManager.getTransaction();
		eTransaction.begin();
		
		Query query = entityManager.createQuery(JPQLForSelectionOperation);
		
		query.setParameter(1, value);
		query.setParameter(2, value);
		query.setParameter(3, value);
		query.setParameter(4, value);
		query.setParameter(5, value);
		
		List <StudentDetails> listOfStudentDetails = query.getResultList();
		
		if(listOfStudentDetails.isEmpty())
			System.out.println("No Data Found Sorry...!!!");
		else
		{
			listOfStudentDetails.stream().forEach((studentDetails)->{
				
				System.out.println("Student Name :"+studentDetails.getStudentname());
				System.out.println("Student MailID :"+studentDetails.getStudentmailid());
				System.out.println("Student MobileNumber :"+studentDetails.getStudentmobilenumber());
				System.out.println("*********------------***********------------------***************");

			});
		}
	}
	
	
	
	
	
	
	
	
	
	
	

}
