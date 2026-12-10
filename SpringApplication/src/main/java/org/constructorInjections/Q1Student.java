/*Assignment 1: Student Management System
Scenario:
A college wants to develop a Student Management System to maintain student information. The
application should store student details and display complete information using Spring Constructor
Injection.
Requirements:
Create a class named Student with the following properties:
Property Data
Type
studentId int
studentName String
courseName String
fees double
instituteName String
academicYear String
placementEligibl
e boolean
Functional Requirements:
1. Create a parameterized constructor to initialize all properties.
2. Use constructor injection to provide values to all properties.
3. Create a method to display complete student information.
4. Configure the class as a Spring bean using XML configuration.
5. Inject all values using the appropriate XML constructor arguments.
6. Retrieve the bean from the Spring container.
7. Display student information through the Main class.
Expected Output:
Student Management System

Student ID: 101

Student Name: Rahul Sharma
Course Name: Java Full Stack
Fees: 45000.0
Institute Name: ABC Institute
Academic Year: 2026-2027
Placement Eligible: true*/



package org.constructorInjections;

public class Q1Student {
	public Q1Student(int studentId,String studentName,String courseName,double fees,String instituteName,String academicYear,boolean placementEligible)
	{
		System.out.println("Student Management System");
		System.out.println("Student ID: "+studentId);
		System.out.println("Student Name: "+studentName);
		System.out.println("Course Name: "+courseName);
		System.out.println("Fees: "+fees);
		System.out.println("Institute Name: "+instituteName);
		System.out.println("Academic Year: "+academicYear);
		System.out.println("Placement Eligible: "+placementEligible);
	}
}
