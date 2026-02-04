package com.absconsultation.kpi.payload;

import com.absconsultation.kpi.utils.Role;

public class UserPayload {

	private long id;
	
	private String name;
	
	private String email;
	
	private Role role;
	
	private String contact;
	
	private String backupContact;
	
	private String password;
	
	public UserPayload() {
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getBackupContact() {
		return backupContact;
	}

	public void setBackupContact(String backupContact) {
		this.backupContact = backupContact;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
