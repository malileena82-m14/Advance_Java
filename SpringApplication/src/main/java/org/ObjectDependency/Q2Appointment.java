/*3. Create a class named Appointment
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
Display complete patient and doctor information.*/

package org.ObjectDependency;

public class Q2Appointment {
	int appointmentId;
	String appointmentDate;
	String appointmentTime;
	Q2Patient patient;
	Q2Doctor doctor;
	
	public Q2Appointment(int appointmentId,String appointmentDate,String appointmentTime,Q2Patient patient,Q2Doctor doctor)
	{
		this.appointmentId = appointmentId;
		this.appointmentDate = appointmentDate;
		this.appointmentTime = appointmentTime;
		this.patient = patient;
		this.doctor = doctor;
	}
	public void display()
	{
		patient.pdisplay();
		doctor.ddisplay();
		System.out.println("\nAppointment Details");
		System.out.println("Appointment ID: "+appointmentId);
		System.out.println("Appointment Date: "+appointmentDate);
		System.out.println("Appointment Time: "+appointmentTime);
	}
}
