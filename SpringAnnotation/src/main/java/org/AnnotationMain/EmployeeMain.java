package org.AnnotationMain;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.AnnotationModel.*;
import org.TestConfig.TestConfig;


public class EmployeeMain {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(TestConfig.class);
		Employee e1 = (Employee)context.getBean("emp");
		e1.show();
	}
}
