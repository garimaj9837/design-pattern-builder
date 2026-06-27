package com.lld;

public class StudentBuilderApplication {

	public static void main(String[] args) {

		Student s1 = new Student.StudentBuilder("Garima").setRollNumber(1).setAge(17).setGrade(12).setSection('A')
				.build();

		System.out.println("name: " + s1.getName() + " rollNumber: " + s1.getRollNumber() + " age: " + s1.getAge()
				+ " grade: " + s1.getGrade() + " section: " + s1.getSection());

	}

}
