/*Assignment 3: Hospital Medical Test Management System
Healthcare Domain
Intermediate
Description
Develop a Hospital Medical Test Management System using Spring Constructor Injection with
multiple object dependencies.
The application should maintain patient details, laboratory information, and medical test
information.
A MedicalTest object should contain Patient and Laboratory objects. These objects must be injected
through the constructor.
Scenario
A hospital laboratory wants to develop an application to manage medical tests conducted for
patients.

When a patient visits the laboratory, a medical test is assigned. The test is conducted by a particular
laboratory, and the system should maintain test details along with patient and laboratory
information.
The application should display the complete medical test report information.
Requirements
1. Create a class named Patient
Properties:
Property Data
Type
patientId int
patientName String
age int
bloodGroup String
contactNumbe
r String
Requirements:
Create a parameterized constructor.
Initialize all properties through the constructor.
Create a method to display patient details.
2. Create a class named Laboratory
Properties:
Property Data
Type
labId int
labName String
labLocatio
n String
labContact String
Requirements:
Create a parameterized constructor.
Initialize all properties through the constructor.

Create a method to display laboratory details.
3. Create a class named MedicalTest
Properties:
Property Data Type
testId int
testName String
testDate String
testCharge
s double
patient Patient (Object)
laboratory Laboratory
(Object)
Requirements:
Create a parameterized constructor.
Inject Patient and Laboratory objects through the constructor.
Create a method to display medical test details.
Display patient information.
Display laboratory information.
Display test information and charges.
4. Spring Configuration Requirements
Configure all three classes as Spring beans.
Inject Patient and Laboratory objects into MedicalTest.
Use constructor injection for all dependencies.
Use XML ref for object dependency injection.
Retrieve the MedicalTest bean from the Spring container.
Expected Output
HOSPITAL MEDICAL TEST MANAGEMENT SYSTEM

Patient Details
Patient ID: 301
Patient Name: Priya Deshmukh
Age: 28
Blood Group: B+
Contact Number: 9876543210

Laboratory Details
Lab ID: 701
Lab Name: City Diagnostic Center
Lab Location: Pune
Lab Contact: 02012345678

Medical Test Details
Test ID: 9001
Test Name: Complete Blood Count (CBC)
Test Date: 09-12-2026
Test Charges: 600.0
*/

package org.ObjectDependency;

public class Q3Patient {
	int patientId;
	String patientName;
	int age;
	String bloodGroup;
	String contactNumber;
	
	public Q3Patient(int patientId,String patientName,int age,String bloodGroup,String contactNumber)
	{
		this.patientId = patientId;
		this.patientName = patientName;
		this.age = age;
		this.bloodGroup = bloodGroup;
		this.contactNumber = contactNumber;
	}
	public void pdisplay()
	{
		System.out.println("HOSPITAL MEDICAL TEST MANAGEMENT SYSTEM");
		System.out.println("Patient Details");
		System.out.println("Patient ID: "+patientId);
		System.out.println("Patient Name: "+patientName);
		System.out.println("Age: "+age);
		System.out.println("Blood Group: "+bloodGroup);
		System.out.println("Contact Number: "+contactNumber);
	}
}
