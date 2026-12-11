package org.ObjectDependency;
import java.util.Scanner;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Q4BankDomainMain {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Q4BankDomain.xml");
		Q4Atm a = (Q4Atm)context.getBean("a");
		
		Scanner xyz = new Scanner(System.in);
		System.out.println("Enter your withdraw amount");
		int with = xyz.nextInt();
		a.withdraw(with);
	}

}
