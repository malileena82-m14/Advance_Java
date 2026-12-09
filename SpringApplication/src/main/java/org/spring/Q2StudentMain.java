package org.spring;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Q2StudentMain {
	public static void main(String x[])
	{
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("test.xml");
		Object obj = context.getBean("s");
		Q2Student s = (Q2Student)obj;
		s.show();
	}
}
