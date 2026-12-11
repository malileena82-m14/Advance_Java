package org.ObjectDependency;

public class Q4Atm {
	private Q4BankAccountDomain bankAccount;
	
	public Q4Atm(Q4BankAccountDomain bankAccount)
	{
		this.bankAccount = bankAccount;
	}
	public void withdraw(int withdraw)
	{
		bankAccount.display();
		if(withdraw>=bankAccount.getBalance())
		{
			System.out.println("Insuffient Balance");
		}
		else
		{
			double amt = bankAccount.getBalance()-withdraw;
			System.out.println("Withdraw Balance");
			System.out.println("Available balance "+amt);
		}
	}
}
