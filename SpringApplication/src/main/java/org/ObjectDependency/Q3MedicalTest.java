/*Create a method to display laboratory details.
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
Display test information and charges.*/

package org.ObjectDependency;

public class Q3MedicalTest {
	int testId;
	String testName;
	String testDate;
	double testCharge;
	Q3Patient patient;
	Q3Laboratory laboratory;
	
	public Q3MedicalTest(int testId,String testName,String testDate,double testCharge,Q3Patient patient,Q3Laboratory laboratory)
	{
		this.testId = testId;
		this.testName = testName;
		this.testDate = testDate;
		this.testCharge = testCharge;
		this.patient = patient;
		this.laboratory = laboratory;
	}
	public void display()
	{
		patient.pdisplay();
		laboratory.ldisplay();
		System.out.println("\nMedical Test Details");
		System.out.println("Test ID: "+testId);
		System.out.println("Test Name: "+testName);
		System.out.println("Test Date: "+testDate);
		System.out.println("Test Charges: "+testCharge);
	}
}
