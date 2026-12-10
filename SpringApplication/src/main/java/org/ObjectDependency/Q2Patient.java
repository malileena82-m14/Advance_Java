/*Assignment 2: Hospital Patient Management System
Healthcare Domain
Beginner
Description
Develop a Hospital Patient Management System using Spring Constructor Injection with object
dependency.
The application should maintain patient information and doctor information. Each patient is
assigned to a particular doctor.
The Appointment class should receive both Patient and Doctor objects through its constructor.
Scenario
A hospital wants to develop an application to manage patient appointments.
When a patient visits the hospital, their personal details and assigned doctor&#39;s information should be
maintained along with appointment details.
The application should display complete appointment information, including patient and doctor
details.
Requirements
1. Create a class named Patient
Properties:
Property Data
Type
patientId int
patientName String
age int
gender String
contactNumbe
r String
Requirements:
Create a parameterized constructor.
Initialize all properties through the constructor.
Create a method to display patient information.
2. Create a class named Doctor
Properties:
Property Data

Type
doctorId int
doctorName String
specialization String
consultationFee
s double
Requirements:
Create a parameterized constructor.
Initialize all properties through the constructor.
Create a method to display doctor information.
3. Create a class named Appointment
Properties:
Property Data Type
appointmentId int
appointmentDate String
appointmentTim
e String
patient Patient
(Object)
doctor Doctor (Object)
Requirements:
Create a parameterized constructor.
Inject Patient and Doctor objects through the constructor.
Create a method to display appointment details.
Display complete patient and doctor information.
4. Spring Configuration Requirements
Configure all three classes as Spring beans.
Inject Patient and Doctor objects into Appointment using constructor injection.
Use XML ref for object dependencies.
Retrieve the Appointment bean from the Spring container.

Expected Output
HOSPITAL PATIENT MANAGEMENT SYSTEM
Patient Details
Patient ID: 201
Patient Name: Amit Patil
Age: 35
Gender: Male
Contact Number: 9876543210

Doctor Details
Doctor ID: 501
Doctor Name: Dr. Sneha Kulkarni
Specialization: Cardiologist
Consultation Fees: 800.0

Appointment Details
Appointment ID: 1001
Appointment Date: 10-12-2026
Appointment Time: 11:30 AM */

package org.ObjectDependency;

public class Q2Patient {
	int patientId;
	String patientName;
	int age;
	String gender;
	String contactNumber;
	
	public Q2Patient(int patientId,String patientName,int age,String gender,String contactNumber)
	{
		this.patientId = patientId;
		this.patientName = patientName;
		this.age = age;
		this.gender = gender;
		this.contactNumber = contactNumber;
	}
	public void pdisplay()
	{
		System.out.println("HOSPITAL PATIENT MANAGEMENT SYSTEM");
		System.out.println("Patient Details");
		System.out.println("Patient ID: "+patientId);
		System.out.println("Patient Name: "+patientName);
		System.out.println("Age: "+age);
		System.out.println("Gender: "+gender);
		System.out.println("Contact Number: "+contactNumber);
	}
}
