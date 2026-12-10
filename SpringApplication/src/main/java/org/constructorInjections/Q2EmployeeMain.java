package org.constructorInjections;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Q2EmployeeMain {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Q2Employee.xml");
		Q2Employee e = (Q2Employee)context.getBean("e");
		e.display();
	}

}
