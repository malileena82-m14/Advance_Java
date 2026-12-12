/*2. Banking Domain – Loan Application System
Scenario:
A bank provides personal loans to customers. Before approving a loan, the bank checks the
customer&#39;s employment details and monthly income to determine loan eligibility.
The LoanApplication class requires an object of the Customer class to access customer
information and evaluate loan eligibility.
Requirements:
1. Create a Customer class to maintain customer details such as customer ID, customer
name, monthly income, and employment type.
2. Create a LoanApplication class to manage loan application details.
3. The LoanApplication class must depend on the Customer class.
4. Accept customer details and requested loan amount.
5. Verify the customer&#39;s monthly income.
6. Check whether the customer is salaried or self-employed.
7. Approve the loan if the customer satisfies the specified eligibility criteria.
8. Reject the loan if the customer does not satisfy the eligibility criteria.
9. Display customer information and loan application status.
Object Dependency: LoanApplication depends on Customer.*/

package org.ObjectDependency;
public class Q5LoanApplication {
	private Q5Customer c;
	
	public Q5LoanApplication(Q5Customer c)
	{
		this.c = c;
	}
	public void ldisplay(int loanamt)
	{
		c.cdisplay();
		if(c.getMonthlyIncome()>=25000)
		{
			System.out.println("Customer Income: Eligible");
		}
		if(c.getEmploymentType().equals("Salaried") || c.getEmploymentType().equals("Self-employed"))
		{
			System.out.println("Valid employee type");
		}
		else
		{
			System.out.println("Invalid employee type");
		}
		if(c.getMonthlyIncome() >= 25000 && (c.getEmploymentType().equals("Salaried") || c.getEmploymentType().equals("self-employed")) && loanamt > 0)
		{
			System.out.println("Loan application : Approved");
		}
		else
		{
			System.out.println("Loan application : Rejected");
		}
	}
}
