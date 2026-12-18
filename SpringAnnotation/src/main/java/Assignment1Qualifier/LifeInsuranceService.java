package Assignment1Qualifier;

import org.springframework.stereotype.Component;

@Component("l")
public class LifeInsuranceService implements InsuranceService{

	@Override
	public void getInsuranceDetails() {
		System.out.println("Life Insurance Details");
	}

}
