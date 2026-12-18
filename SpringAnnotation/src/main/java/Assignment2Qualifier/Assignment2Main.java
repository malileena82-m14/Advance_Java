package Assignment2Qualifier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class Assignment2Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(EducationConfig.class);
		
		StudentController s1 = (StudentController)context.getBean("s");
		s1.show();
		context.close();
	}

}
