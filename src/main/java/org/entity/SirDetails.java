package org.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class SirDetails {
	
	@Id
	private int sirID;
	private String sirName;
	private String subject;
	
	
	public SirDetails()
	{
		
	}


	public SirDetails(int sirID, String sirName, String subject) {
		this.sirID = sirID;
		this.sirName = sirName;
		this.subject = subject;
	}


	public int getSirID() {
		return sirID;
	}


	public void setSirID(int sirID) {
		this.sirID = sirID;
	}


	public String getSirName() {
		return sirName;
	}


	public void setSirName(String sirName) {
		this.sirName = sirName;
	}


	public String getSubject() {
		return subject;
	}


	public void setSubject(String subject) {
		this.subject = subject;
	}


	@Override
	public String toString() {
		return "SirDetails [sirID=" + sirID + ", sirName=" + sirName + ", subject=" + subject + "]";
	}
	
	
	
	
	
	

}
