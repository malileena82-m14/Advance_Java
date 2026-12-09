/*
Assignment 3: Product Management System
Problem Statement: Develop a Product Management System using a single POJO class named Product.
Description:
Create a Product class with the following properties:
1. Product ID
2. Product Name
3. Brand Name
4. Product Price
5. Quantity


Requirements:
Create private data members.
Implement setter methods for all properties.
Create a method to calculate and display the total product value (Price × Quantity).
Create an object of the Product class.
Inject product information using setter methods.
Display product details and total product value.

Expected Output:
Product ID: 201
Product Name: Laptop
Brand Name: Dell
Product Price: 55000
Quantity: 2
Total Product Value: 110000
*/

package org.spring;

public class Q4Product {
	private int id;
	private String name;
	private String brandName;
	private int price;
	private int quantity;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public void show()
	{
		System.out.println("Product ID: "+id);
		System.out.println("Product Name: "+name);
		System.out.println("Brand Name: "+brandName);
		System.out.println("Product Price: "+price);
		System.out.println("Quantity: "+quantity);
		System.out.println("Total Product Value: "+(price*quantity));
	}
}
