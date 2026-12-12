package org.ObjectDependency;

public class Q5Customer {
	private int customerId;
	private String customerName;
	private int monthlyIncome;
	private String employmentType;
	
	public Q5Customer(int customerId,String customerName,int monthlyIncome,String employmentType)
	{
		this.customerId = customerId;
		this.customerName = customerName;
		this.monthlyIncome = monthlyIncome;
		this.employmentType = employmentType;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public int getMonthlyIncome() {
		return monthlyIncome;
	}
	public void setMonthlyIncome(int monthlyIncome) {
		this.monthlyIncome = monthlyIncome;
	}
	public String getEmploymentType() {
		return employmentType;
	}
	public void setEmploymentType(String employmentType) {
		this.employmentType = employmentType;
	}
	
	public void cdisplay()
	{
		System.out.println("Customer ID: "+customerId);
		System.out.println("Customer Name: "+customerName);
		System.out.println("Monthly Income: "+monthlyIncome);
		System.out.println("Employment Type: "+employmentType);
	}
}

