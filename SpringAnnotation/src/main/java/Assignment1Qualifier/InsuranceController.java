package Assignment1Qualifier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.*;
@Component("i")
public class InsuranceController {
	@Autowired
	@Qualifier("l")
	InsuranceService insurance;
	
	public void DisplayDetails()
	{
		this.insurance = insurance;
	}
	public void show()
	{
		insurance.getInsuranceDetails();
	}
}
