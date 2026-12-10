package org.ObjectDependency;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class Q3MedicalMain {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("Q3medicalObj.xml");
		Q3MedicalTest m = (Q3MedicalTest)context.getBean("m");
		m.display();
	}
}
