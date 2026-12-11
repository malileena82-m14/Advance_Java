/*1. Banking Domain – ATM Cash Withdrawal System
Scenario:
A bank provides ATM facilities to customers for withdrawing cash. When a customer initiates
a withdrawal, the ATM machine requires an object of the BankAccount class to verify the
account balance and perform the withdrawal operation.
Requirements:
1. Create a BankAccount class to maintain customer account details such as account
number, account holder name, and available balance.
2. Create an ATM class to perform ATM operations.
3. The ATM class must depend on the BankAccount class.
4. The ATM should accept the customer&#39;s account number and withdrawal amount.
5. Verify whether the customer has sufficient account balance.
6. Check whether the requested withdrawal amount is available in the ATM.
7. Deduct the withdrawal amount from the customer&#39;s account balance.
8. Display the updated account balance and transaction status.
9. If sufficient balance is unavailable, display an appropriate error message.
Object Dependency: ATM depends on BankAccount.
*/

package org.ObjectDependency;

public class Q4BankAccountDomain {
	private int accountNumber;
	private String accountHolderName;
	private double balance;
	
	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public Q4BankAccountDomain(int accountNumber,String accountHolderName,double balance)
	{
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}
	public void display()
	{
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Account HolderName: "+accountHolderName);
		System.out.println("Balance: "+balance);
	}
}
