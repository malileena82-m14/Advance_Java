package Assignment3Primary;

import org.springframework.stereotype.Component;

@Component("debit")
public class DebitCardPaymentService implements PaymentService{

	@Override
	public void getBankDetails() {
		System.out.println("DebitCard Payment");
	}

}
