/*2. Create a class named Doctor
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
Create a method to display doctor information.*/

package org.ObjectDependency;

public class Q2Doctor {
	int doctorId;
	String doctorName;
	String specialization;
	double consultationFees;
	
	public Q2Doctor(int doctorId,String doctorName,String specialization,double consultationFees)
	{
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.specialization = specialization;
		this.consultationFees = consultationFees;
	}
	public void ddisplay()
	{
		System.out.println("\nDoctor Details");
		System.out.println("Doctor ID: "+doctorId);
		System.out.println("Doctor Name: "+doctorName);
		System.out.println("Specialization: "+specialization);
		System.out.println("Consultation Fees: "+consultationFees);
	}
}
