package org;

import java.util.Scanner;

import org.service.StudentService;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
    	StudentService studentService = new StudentService();
        System.out.println("Enter \n1.For Student Registration \n2.For Update EmailID \n3.Display Student Details Based on Student Id"
        		+ " \n4.Delete Student Details by using Student Id \n5.Update Student MailId by using MobileNumber"
        		+ "\n6.Update Student Percentage By Stream  \n7.Update Student Percentage By MailID "
        		+ "\n8.Delete Student details By Using Percentage \n9.Select Student Details ByUsing MobileNumber"
        		+ "\n10.Select Student details ByUsing Student Gender \n11.Print Student Details Gender Or Name Or Stream Or "
        		+ "Degree Or MailID");
        
        int choice = sc.nextInt();
        
        switch (choice) {
		case 1:
			break;
		case 2:
			break;
		case 3:
			break;
		case 4:
			break;
		case 5:
			studentService.updateMailIDByUsingMobileNumberWithTheHelpOfJPQL();
			break;
		case 6:
			studentService.updateStudentPercentageByUsingStream();
			break;
		case 7:
			studentService.updateStudentPercentageByUsingMailID();
			break;
		case 8:
			studentService.deleteStudentDetailsByUsingPercentage();
			break;
		case 9:
			studentService.selectStudentDetailsByUsingMobileNumber();
			break;
		case 10:
			studentService.selectStudentDetailsByUsingStudentGender();
			break;
		case 11:
			studentService.printStudentDetailsByUsingGenderOrNameOrStreamOrDegreeOrMailID();
			break;

		default:
			break;
		}
    }
}
