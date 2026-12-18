package Assignment3Primary;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class Assignment2Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(PaymentConfig.class);
		PaymentController ps = (PaymentController)context.getBean("pc");
		ps.show();
	}

}
