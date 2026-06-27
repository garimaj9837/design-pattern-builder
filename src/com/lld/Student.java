package com.lld;

public class Student {
	
	private final String name; // you can keep field final here, for better immutability
	private final int rollNumber;
	private int grade;
	private char section;
	private long age;
	
	//private to make this immutable
	private Student(StudentBuilder studentBuilder){
		this.name=studentBuilder.name;
		this.rollNumber=studentBuilder.rollNumber;
		this.grade=studentBuilder.grade;
		this.section=studentBuilder.section;
		this.age=studentBuilder.age;
		
	}
	//you can add getter or toString in StudentClass, builder only responsible for setting field
	
	public String getName() {
		return name;
	}

	public int getRollNumber() {
		return rollNumber;
	}

	public int getGrade() {
		return grade;
	}

	public char getSection() {
		return section;
	}

	public long getAge() {
		return age;
	}
	
	//should be static, so outside class can call directly
	//Nested, as no independent existence, and if not nested then Student constructor needs to be public
	static class StudentBuilder{
		
		//Mandatory
		private String name;
		//Optional
		private int rollNumber;
		private int grade;
		private char section;
		private long age;
		
		StudentBuilder(String name){
			this.name=name;
		}
		
		//Needs to return Builder to allow chaining
		public StudentBuilder setRollNumber(int rollNumber) {
			this.rollNumber=rollNumber;
			return this;
		}
		
		public StudentBuilder setGrade(int grade) {
			this.grade=grade;
			return this;
		}
		
		public StudentBuilder setSection(char section) {
			this.section=section;
			return this;
		}
		
		public StudentBuilder setAge(long age) {
			this.age=age;
			return this;
		}
		
		//call when we done chaining, and need to return actual object
		public Student build() {
			return new Student(this);
		}
		
	}
	
}
