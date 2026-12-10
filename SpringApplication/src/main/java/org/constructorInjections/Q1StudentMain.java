package org.constructorInjections;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Q1StudentMain {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("constructor.xml");
		Q1Student s = (Q1Student)context.getBean("s");
	}

}
