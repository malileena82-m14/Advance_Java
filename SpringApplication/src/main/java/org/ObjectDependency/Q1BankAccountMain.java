package org.ObjectDependency;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Q1BankAccountMain {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Q1Bankobj.xml");
		Q1BankAccount b = (Q1BankAccount)context.getBean("b");
		b.display();
	}

}
