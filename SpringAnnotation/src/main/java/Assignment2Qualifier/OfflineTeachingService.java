package Assignment2Qualifier;

import org.springframework.stereotype.Component;

@Component("Offline")
public class OfflineTeachingService implements TeachingService{

	@Override
	public void getTeachingDetails() {
		System.out.println("Offline Teaching");
	}

}
