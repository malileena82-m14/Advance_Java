/*2. Create a class named Laboratory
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
*/

package org.ObjectDependency;

public class Q3Laboratory {
	int labId;
	String labName;
	String labLocation;
	String labContact;
	
	public Q3Laboratory(int labId,String labName,String labLocation,String labContact)
	{
		this.labId = labId;
		this.labName = labName;
		this.labLocation = labLocation;
		this.labContact = labContact;
	}
	public void ldisplay()
	{
		System.out.println("\nLaboratory Details");
		System.out.println("Lab ID: "+labId);
		System.out.println("Lab Name: "+labName);
		System.out.println("Lab Location: "+labLocation);
		System.out.println("Lab Contact: "+labContact);
	}
}
