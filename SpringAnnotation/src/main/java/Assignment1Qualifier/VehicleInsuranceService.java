package Assignment1Qualifier;

import org.springframework.stereotype.Component;

@Component("v")
public class VehicleInsuranceService implements InsuranceService{

	@Override
	public void getInsuranceDetails() {
		System.out.println("Vehicle Insurance Details");
	}

}
