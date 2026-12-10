package org.ObjectDependency;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Q2HealthMain {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Q2HealthObj.xml");
		Q2Appointment a = (Q2Appointment)context.getBean("a");
		a.display();
	}

}
