package Assignment5BeanLifeCycle;
import org.TestConfig.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DoctorServiceMain {
	public static void main(String x[])
	{
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(TestConfig.class);
		DoctorService d = (DoctorService)context.getBean("d");
		
		d.displayDoctorDetails();
		context.close();
	}
}
