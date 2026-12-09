package org.spring;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Q3EmployeeSystemMain {
	public static void main(String x[])
	{
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("test.xml");
		Object obj = context.getBean("emp");
		Q3EmployeeSystem s = (Q3EmployeeSystem)obj;
		s.show();
	}
}
