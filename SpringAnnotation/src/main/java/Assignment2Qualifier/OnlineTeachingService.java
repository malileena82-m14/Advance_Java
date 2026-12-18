package Assignment2Qualifier;

import org.springframework.stereotype.Component;

@Component("online")
public class OnlineTeachingService implements TeachingService{

	@Override
	public void getTeachingDetails() {
		System.out.println("Online Teaching");
	}

}
