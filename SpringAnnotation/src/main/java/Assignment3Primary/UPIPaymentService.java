package Assignment3Primary;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("upi")
@Primary
public class UPIPaymentService implements PaymentService{

	@Override
	public void getBankDetails() {
		System.out.println("UPI Payment");
	}

}
