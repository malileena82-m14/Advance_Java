package Assignment6HotelManagement;
import org.TestConfig.TestConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
public class RoomBookMain {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(TestConfig.class);
		RoomBookingService r = (RoomBookingService)context.getBean("r");
		r.DisplayRoom();
		r.bookRoom();
		context.close();
	}

}
