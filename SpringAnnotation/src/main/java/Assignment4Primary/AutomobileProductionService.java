package Assignment4Primary;

import org.springframework.stereotype.Component;

@Component("a")
public class AutomobileProductionService implements ProductionService{

	@Override
	public void product() {
		System.out.println("Automobile Production Service");
	}

}
