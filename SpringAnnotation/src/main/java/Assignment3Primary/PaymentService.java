/*Topic 2: @Primary Annotation
Assignment 3: Banking Management System
Scenario: A banking application supports different payment methods such as UPI, Net Banking
and Debit Card.
Requirements:
1. Create an interface PaymentService.
2. Implement three classes:
o UPIPaymentService
o NetBankingPaymentService
o DebitCardPaymentService
3. Annotate all implementation classes using @Component.
4. Apply @Primary to UPIPaymentService.
5. Inject PaymentService into PaymentController without using @Qualifier.
6. Display which payment service Spring selects by default.
Expected Output: Spring should automatically select UPIPaymentService because it is marked
with @Primary.
*/

package Assignment3Primary;

public interface PaymentService {
	void getBankDetails();
}
