package org.spring;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Q4ProductMain {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("test.xml");
		Object obj = context.getBean("p");
		Q4Product p = (Q4Product)obj;
		p.show();
	}

}
