package Assignment3Primary;

import org.springframework.stereotype.Component;

@Component("net")
public class NetBankingPaymentService implements PaymentService{

	@Override
	public void getBankDetails() {
		System.out.println("Net Banking Payment");
	}

}
