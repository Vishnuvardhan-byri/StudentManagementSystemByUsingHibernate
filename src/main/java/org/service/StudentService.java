package org.service;

import java.util.Scanner;

import org.dao.StudentDAO;

public class StudentService {
	
	Scanner sc = new Scanner(System.in);
	StudentDAO studentDAO = new StudentDAO();
	
	
	public void studentRegistration()
	{
		System.out.println("Enter Student Name");
		String name = sc.next();
		System.out.println("Enter Student Age");
		int age = sc.nextInt();
		System.out.println("Enter Student MailID");
		String mailID = sc.next();
		System.out.println("Enter Student Gender");
		String gender = sc.next();
		System.out.println("Enter Student Password");
		String password = sc.next();
		System.out.println("Enter Student MobileNumber");
		long mobileNumber = sc.nextLong();
		System.out.println("Enter Student YOP");
		String yop = sc.next();
		System.out.println("Enter Student DOB");
		String dob = sc.next();
		System.out.println("Enter Student Stream");
		String stream = sc.next();
		System.out.println("Enter Student Degree");
		String degree = sc.next();
		System.out.println("Enter Student Percentage");
		double percentage = sc.nextDouble();
		System.out.println("Enter Student Address ");
		String address = sc.next();
		
	}	
	
	
	public void updateMailIDByUsingMobileNumberWithTheHelpOfJPQL() {

		System.out.println("Enter MobileNumber");
		long mNumber = sc.nextLong();
		System.out.println("Enter Your new MailID to Update");
		String newMailID = sc.next();
		
		studentDAO.updatingMailIDByUsingMobileNumberTakingHelpOfJPQL(mNumber, newMailID);
		
	}
	
	
	public void updateStudentPercentageByUsingStream() {

		System.out.println("Enter Student Stream");
		String stream = sc.next();
		System.out.println("Enter Student Percentage");
		double percentage = sc.nextDouble();
		
		studentDAO.updateStudentPercentageByUsingStudentStream(percentage, stream);
	}
	
	public void updateStudentPercentageByUsingMailID() {

		System.out.println("Enter Student MailID");
		String mailID = sc.next();
		System.out.println("Enter Student Percentage");
		double percentage = sc.nextDouble();
		
		studentDAO.updateStudentPercentageByUsingStudentMailID(percentage, mailID);
	}
	
	
	public void deleteStudentDetailsByUsingPercentage() {

		System.out.println("Enter Student Percentage");
		double percentage = sc.nextDouble();
		
		studentDAO.deleteStudentDetailsByPercentage(percentage);
	}
	
	
	public void selectStudentDetailsByUsingMobileNumber() {

		System.out.println("Enter MobileNumber");
		long mNumber = sc.nextLong();
		
		studentDAO.selectStudentDetailsByUsingMobileNumber(mNumber);
	}
	
	
	
	public void selectStudentDetailsByUsingStudentGender() {

		System.out.println("Enter Student gender..");
		String gender = sc.next();
		
		studentDAO.selectingStudentDetailsByUsingGender(gender);
	}
	
	
	public void printStudentDetailsByUsingGenderOrNameOrStreamOrDegreeOrMailID() {

		System.out.println("Enter Gender Or Name Or Stream Or Degree Or MailID");
		String value = sc.next();
		studentDAO.printStudentDetailsByUsingGenderOrNameOrStreamOrDegreeOrMailID(value);
	}
	
	
	
	

}
