/*Assignment 2: Employee Management System
Problem Statement:  Develop an Employee Management System using a single POJO class named Employee.
Description:
Create an Employee class with the following properties:
1. Employee ID
2. Employee Name
3. Department
4. Designation
5. Salary

Requirements:
Declare all variables as private.
Create setter methods for injecting values.
Create a method to display employee information.
Create an object of the Employee class.
Inject employee details using setter methods only.
Display all employee information.

Expected Output:
Employee ID: 501
Employee Name: Amit Sharma
Department: IT
Designation: Software Developer
Salary: 45000

*/

package org.spring;

public class Q3EmployeeSystem {
	private int empid;
	private String empName;
	private String dept;
	private String design;
	private int salary;
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public String getDesign() {
		return design;
	}
	public void setDesign(String design) {
		this.design = design;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public void show()
	{
		System.out.println(empid+"\t"+empName+"\t"+dept+"\t"+design+"\t"+salary);
	}
}
