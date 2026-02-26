package com.collection;

public class Student {
	int Id ;
	String Name ;
	
	
	
	public Student() {
		super();
	}



	public Student(int id, String name) {
		super();
		Id = id;
		Name = name;
	}



	public int getId() {
		return Id;
	}



	public void setId(int id) {
		Id = id;
	}



	public String getName() {
		return Name;
	}



	public void setName(String name) {
		Name = name;
	}



	@Override
	public String toString() {
		return "StudentDetails [Id=" + Id + ", Name=" + Name + ", getId()=" + getId() + ", getName()=" + getName()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}
	
	
	
}




