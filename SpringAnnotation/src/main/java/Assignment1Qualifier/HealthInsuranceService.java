package Assignment1Qualifier;

import org.springframework.stereotype.Component;

@Component("h")
public class HealthInsuranceService implements InsuranceService{

	@Override
	public void getInsuranceDetails() {
		System.out.println("Health Insurance Details");
	}

}
