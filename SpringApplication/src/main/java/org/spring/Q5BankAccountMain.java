package org.spring;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Q5BankAccountMain {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("test.xml");
		Object obj = context.getBean("b");
		Q5BankAccount b = (Q5BankAccount)obj;
		b.show();
	}

}
