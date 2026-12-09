package org.spring;

public class Q5BankAccount {
	private int accNum;
	private String name;
	private String bankName;
	private String accType;
	private int balance;
	public int getAccNum() {
		return accNum;
	}
	public void setAccNum(int accNum) {
		this.accNum = accNum;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getAccType() {
		return accType;
	}
	public void setAccType(String accType) {
		this.accType = accType;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	public void show()
	{
		System.out.println("Account Number: "+accNum);
		System.out.println("Account Holder Name: "+name);
		System.out.println("Bank Name: "+bankName);
		System.out.println("Account Type: "+accType);
		System.out.println("Account Balance: "+balance);
		
		if(balance>10000)
		{
			System.out.println("Balance Status: Sufficient Balance");
		}
		else
		{
			System.out.println("Balance Status: not Sufficient Balance");
		}
	}
}
