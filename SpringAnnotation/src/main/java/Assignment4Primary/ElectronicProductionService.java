package Assignment4Primary;

import org.springframework.stereotype.Component;

@Component("e")

public class ElectronicProductionService implements ProductionService{

	@Override
	public void product() {
		System.out.println("Electronic Production Service");
	}

}
