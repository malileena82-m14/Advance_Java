package Assignment4Primary;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class Assignment4Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ManuConfig.class);
		ProductionController ps = (ProductionController)context.getBean("pc");
		ps.show();
	}

}
