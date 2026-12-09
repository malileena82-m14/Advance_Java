package org.spring;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Q6CourseMain {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("test.xml");
		Object obj = context.getBean("c");
		Q6Course c = (Q6Course)obj;
		c.show();
	}

}
