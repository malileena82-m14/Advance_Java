package org.spring;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Q1EmployeeMain {
	public static void main(String x [])
	{
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("test.xml");
		Object obj = context.getBean("e");
		Q1Employee e = (Q1Employee)obj;
		e.show();
	}
}
