package Assignment4Primary;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("f")
@Primary
public class FurnitureProductionService implements ProductionService{

	@Override
	public void product() {
		System.out.println("Furniture Production Service");
	}

}
