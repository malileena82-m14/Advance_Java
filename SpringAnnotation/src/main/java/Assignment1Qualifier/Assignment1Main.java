package Assignment1Qualifier;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Assignment1Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		InsuranceController a = (InsuranceController)context.getBean("i");
		a.show();
	}
}
