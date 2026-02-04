package com.absconsultation.kpi.model;

import java.util.Set;

import com.absconsultation.kpi.utils.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "app_user")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(nullable = false)
	private String name;
	
	@Column(unique = true, nullable = false)
	private String email;
	
	private Role role;
	
	private String contact;
	
	private String backupContact;
	
	@Column(nullable = false)
	private String password;
	
	@OneToMany(mappedBy = "contactPerson")
	private Set<InvestorFirm> investorFirm;
	
	public User() {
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Set<InvestorFirm> getInvestorFirm() {
		return investorFirm;
	}

	public void setInvestorFirm(Set<InvestorFirm> investorFirm) {
		this.investorFirm = investorFirm;
	}

	public String getBackupContact() {
		return backupContact;
	}

	public void setBackupContact(String backupContact) {
		this.backupContact = backupContact;
	}
	
	
	
}
