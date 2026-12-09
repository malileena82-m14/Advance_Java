package org.spring;

public class Q6Course {
	private int id;
	private String cname;
	private String trainerName;
	private String duration;
	private int fees;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getTrainerName() {
		return trainerName;
	}
	public void setTrainerName(String trainerName) {
		this.trainerName = trainerName;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public int getFees() {
		return fees;
	}
	public void setFees(int fees) {
		this.fees = fees;
	}
	public void show()
	{
		System.out.println("Course Idr: "+id);
		System.out.println("Course Name: "+cname);
		System.out.println("Trainer Name: "+trainerName);
		System.out.println("Duration: "+duration);
		System.out.println("Course Fees: "+fees);
		System.out.println("Discount: 10%");
		int finalfee = fees*10/100;
		System.out.println("Final Course Fees: "+(fees-finalfee));
	}
}
