package Assignment3Primary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("pc")
public class PaymentController {
	@Autowired
	PaymentService pay;
	public void display()
	{
		this.pay = pay;
	}
	public void show()
	{
		pay.getBankDetails();
	}
}
