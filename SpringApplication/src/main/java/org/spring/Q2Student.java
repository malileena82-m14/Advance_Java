/*Assignment 1: Student Management System
Problem Statement:
Develop a Student Management System using a single POJO class named Student.
Description:
Create a Student class with the following properties:
1. Student ID
2. Student Name
3. Course Name
4. Email Address
5. Mobile Number
Requirements:
Create private data members for all properties.
Provide setter methods for each property.
Provide a display method to display student information.
Create an object of the Student class.
Inject all property values using setter methods.
Display the complete student details.
Expected Output:

Student ID: 101
Student Name: Rahul Patil
Course Name: Java Full Stack
Email: rahul@gmail.com
Mobile: 9876543210

*/

package org.spring;

public class Q2Student {
	private int id;
	private String sname;
	private String cname;
	private String email;
	private int mob_no;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getMob_no() {
		return mob_no;
	}
	public void setMob_no(int mob_no) {
		this.mob_no = mob_no;
	}
	public void show()
	{
		System.out.println(id+"\t"+sname+"\t"+cname+"\t"+email+"\t"+mob_no);
	}
}
