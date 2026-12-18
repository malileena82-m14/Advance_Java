package Assignment2Qualifier;
import org.springframework.stereotype.Component;

@Component("Hybrid")
public class HybridTeachingService implements TeachingService{

	@Override
	public void getTeachingDetails() {
		System.out.println("Hybrid Teaching");
	}

}
