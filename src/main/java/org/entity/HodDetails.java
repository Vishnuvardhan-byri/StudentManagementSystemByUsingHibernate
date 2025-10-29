package org.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class HodDetails {
	
	@Id
	private int hodid;
	private String hodname;
	private String subject;
	
	public HodDetails()
	{
		
	}

	public HodDetails(int hodid, String hodname, String subject) {
		
		this.hodid = hodid;
		this.hodname = hodname;
		this.subject = subject;
	}

	public int getHodid() {
		return hodid;
	}

	public void setHodid(int hodid) {
		this.hodid = hodid;
	}

	public String getHodname() {
		return hodname;
	}

	public void setHodname(String hodname) {
		this.hodname = hodname;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	@Override
	public String toString() {
		return "HodDetails [hodid=" + hodid + ", hodname=" + hodname + ", subject=" + subject + "]";
	}
	
	
	
	

}
