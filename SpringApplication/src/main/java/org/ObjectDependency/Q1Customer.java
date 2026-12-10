package org.ObjectDependency;

public class Q1Customer {
	int customerId ;
	String customerName;
	String mobileNumber; 
	String email; 
	String address;
	
	public Q1Customer(int customerId,String customerName,String mobileNumber,String email,String address)
	{
		this.customerId = customerId;
		this.customerName = customerName;
		this.mobileNumber = mobileNumber;
		this.email = email;
		this.address = address;
	}
	
	public void cdisplay()
	{
		System.out.println("Customer Details");
		System.out.println("Customer ID: "+customerId);
		System.out.println("Customer Name: "+customerName);
		System.out.println("Mobile Number: "+mobileNumber);
		System.out.println("Email: "+email);
		System.out.println("Address: "+address);
	}
}
