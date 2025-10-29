package org.entity;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Table(name="Student_Details")
@Entity
public class StudentDetails {
	
	@Id     @Column(name = "Student_Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int stuid;
	
	@Column(name = "Student_Name",nullable = false)
	private String studentname;
	
	@Column(name="Student_Age",nullable = false)
	private int studentage;
	
	@Column(name="Student_MailID",nullable = false,unique = true)
	private String studentmailid;
	
	@Column(name="Student_Gender",nullable = false)
	private String studentgender;
	
	@Column(name="Student_Password",nullable = false)
	private String studentPassword;
	
	@Column(name = "Student_MobileNumber",nullable = false,unique = true)
	private long studentmobilenumber;
	
	@Column(name="Year_Of_Passout",nullable = false)
	private Date yearofpassout;
	
	@Column(name="Date_Of_Birth",nullable = false)
	private Date dateofbirth;
	
	@Column(name="Stream",nullable = false)
	private String stream;
	
	@Column(name="Degree",nullable = false)
	private String degree;
	
	@Column(name="Percentage",nullable = false)
	private double percentage;
	
	@Column(name="Address",nullable = false)
	private String address;
	
	
	public StudentDetails()
	{
		
	}


	public StudentDetails(int stuid, String studentname, int studentage, String studentmailid, String studentgender,
			String studentassword, long studentmobilenumber, Date yearofpassout, Date dateofbirth, String stream,
			String degree, double percentage, String address) {
		
		this.stuid = stuid;
		this.studentname = studentname;
		this.studentage = studentage;
		this.studentmailid = studentmailid;
		this.studentgender = studentgender;
		this.studentPassword = studentassword;
		this.studentmobilenumber = studentmobilenumber;
		this.yearofpassout = yearofpassout;
		this.dateofbirth = dateofbirth;
		this.stream = stream;
		this.degree = degree;
		this.percentage = percentage;
		this.address = address;
	}


	public int getStuid() {
		return stuid;
	}


	public void setStuid(int stuid) {
		this.stuid = stuid;
	}


	public String getStudentname() {
		return studentname;
	}


	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}


	public int getStudentage() {
		return studentage;
	}


	public void setStudentage(int studentage) {
		this.studentage = studentage;
	}


	public String getStudentmailid() {
		return studentmailid;
	}


	public void setStudentmailid(String studentmailid) {
		this.studentmailid = studentmailid;
	}


	public String getStudentgender() {
		return studentgender;
	}


	public void setStudentgender(String studentgender) {
		this.studentgender = studentgender;
	}


	public String getStudentPassword() {
		return studentPassword;
	}


	public void setStudentPassword(String studentassword) {
		this.studentPassword = studentassword;
	}


	public long getStudentmobilenumber() {
		return studentmobilenumber;
	}


	public void setStudentmobilenumber(long studentmobilenumber) {
		this.studentmobilenumber = studentmobilenumber;
	}


	public Date getYearofpassout() {
		return yearofpassout;
	}
	
	//Write an Hibernate Program to delete the details of the Student by using student MobileNumber


	public void setYearofpassout(Date yearofpassout) {
		this.yearofpassout = yearofpassout;
	}


	public Date getDateofbirth() {
		return dateofbirth;
	}


	public void setDateofbirth(Date dateofbirth) {
		this.dateofbirth = dateofbirth;
	}


	public String getStream() {
		return stream;
	}


	public void setStream(String stream) {
		this.stream = stream;
	}


	public String getDegree() {
		return degree;
	}


	public void setDegree(String degree) {
		this.degree = degree;
	}


	public double getPercentage() { 
		return percentage;
	}


	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	@Override
	public String toString() {
		return "StudentDetails [stuid=" + stuid + ", studentname=" + studentname + ", studentage=" + studentage
				+ ", studentmailid=" + studentmailid + ", studentgender=" + studentgender + ", studentassword="
				+ studentPassword + ", studentmobilenumber=" + studentmobilenumber + ", yearofpassout=" + yearofpassout
				+ ", dateofbirth=" + dateofbirth + ", stream=" + stream + ", degree=" + degree + ", percentage="
				+ percentage + ", address=" + address + "]";
	}
	
	

}
