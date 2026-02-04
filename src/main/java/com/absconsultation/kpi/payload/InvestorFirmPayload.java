package com.absconsultation.kpi.payload;

import com.absconsultation.kpi.utils.ApplicationStatus;

public class InvestorFirmPayload {

	private long id;
	
	private String name;
	
	private String location;
	
	private String description;
	
	private UserPayload contactPerson;
	
	private String password;
	
	private ApplicationStatus applicationStatus;
	
	public InvestorFirmPayload() {
		super();
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public UserPayload getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(UserPayload contactPerson) {
		this.contactPerson = contactPerson;
	}

	public ApplicationStatus getApplicationStatus() {
		return applicationStatus;
	}

	public void setApplicationStatus(ApplicationStatus applicationStatus) {
		this.applicationStatus = applicationStatus;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
}
