package com.klu.hibernetde;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
	@Id
	private String RegisterNo;
	private String Name;
	private String Department;
	private int Age;
	
	
	public Student() {
		super();
	}

	public Student(String RegisterNo, String Name, String Department, int Age) {
		super();
		this.RegisterNo = RegisterNo;
		this.Name = Name;
		this.Department = Department;
		this.Age = Age;
	}

	public String getRegisterNo() {
		return RegisterNo;
	}

	public void setRegisterNo(String RegisterNo) {
		this.RegisterNo = RegisterNo;
	}

	public String getName() {
		return Name;
	}

	public void setName(String Name) {
		this.Name = Name;
	}

	public String getDepartment() {
		return Department;
	}

	public void setDepartment(String Department) {
		this.Department = Department;
	}

	public int getAge() {
		return Age;
	}

	public void setAge(int Age) {
		this.Age = Age;
	}

	@Override
	public String toString() {
	    return "Student [RegisterNo=" + RegisterNo +
	           ", Name=" + Name +
	           ", Department=" + Department +
	           ", Age=" + Age + "]";
	}

	
	
	
}
