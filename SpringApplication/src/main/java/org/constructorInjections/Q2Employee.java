/*Assignment 2: Employee Salary Management System
Scenario:
A software company wants to develop an Employee Salary Management System to maintain
employee details and calculate annual salary, bonus, tax, and final salary.
The application should use Spring Constructor Injection to initialize employee and salary-related
information.
Requirements:
Create a class named Employee with the following properties:
Property Data
Type
employeeId int
employeeName String
department String
monthlySalary double
companyName String
bonusPercentage double
taxPercentage double
salarySlipEnabled boolean
Functional Requirements:
1. Create a parameterized constructor to initialize all properties.
2. Use constructor injection to provide values to all properties.
3. Create a method to calculate annual salary.
4. Create a method to calculate annual bonus.
5. Create a method to calculate annual tax.
6. Calculate final annual salary after deducting tax.

7. Create a method to display complete employee salary details.
8. Configure the class as a Spring bean using XML configuration.
9. Inject all values using XML constructor arguments.
10. Retrieve the bean from the Spring container and display employee salary details.
Expected Output:
Employee Salary Management System

Company Name: Tech Solutions Pvt Ltd

Employee ID: 501
Employee Name: Amit Patil
Department: Development
Monthly Salary: 50000.0

Annual Salary: 600000.0
Annual Bonus: 60000.0
Tax Amount: 66000.0
Final Annual Salary: 594000.0

Salary Slip Enabled: true
Common Instructions
1. Use Spring Core.
2. Use XML-based configuration.
3. Use constructor injection only.
4. Use primitive and String parameters only.
5. Do not use object dependency injection.
6. Do not use setter injection.
7. Do not use Spring annotations.
8. Create a Main class to load the Spring container and execute the application.
9. Do not use source code from online references; implement the assignments independently.
*/

package org.constructorInjections;

public class Q2Employee {
	int employeeId;
	String employeeName;
	String department;
	double monthlySal;
	String companyName;
	double bonusPer;
	double taxPer;
	boolean salarySlip;
	
	public Q2Employee(int employeeId,String employeeName,String department,double monthlySal,String companyName,double bonusPer,double taxPer,boolean salarySlip)
	{
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.department = department;
		this.monthlySal = monthlySal;
		this.companyName = companyName;
		this.bonusPer = bonusPer;
		this.taxPer = taxPer;
		this.salarySlip = salarySlip;
	}
	double ann;
	double bonus;
	double tax;
	double finalSal;
	
	public void annualSal()
	{
		ann = monthlySal * 12;
	}
	public void annualBonus()
	{
		bonus = ann * bonusPer/100;
	}
	public void annualTax()
	{
		tax = (ann+bonus)*taxPer/100;
	}
	public void calfinal()
	{
		finalSal = ann + bonus-tax;
	}
	
	public void display()
	{
		annualSal();
		annualBonus();
		annualTax();
		calfinal();
		
		System.out.println("Employee Salary Management System");
		System.out.println("Employee ID: "+employeeId);
		System.out.println("Employee Name: "+employeeName);
		System.out.println("Department: "+department);
		System.out.println("Monthly Salary: "+monthlySal);
		System.out.println("Annual Salary: "+ann);
		System.out.println("Annual Bonus: "+bonus);
		System.out.println("Tax Amount: "+tax);
		System.out.println("Final Annual Salary: "+finalSal);
	}
}
