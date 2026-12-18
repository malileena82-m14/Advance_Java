/*Topic 1: @Qualifier Annotation
Assignment 1: Insurance Management System

Scenario: An insurance company provides multiple types of insurance policies, such as Life
Insurance, Health Insurance and Vehicle Insurance.
Requirements:
1. Create an interface InsuranceService.
2. Create three implementation classes:
o LifeInsuranceService
o HealthInsuranceService
o VehicleInsuranceService
3. Annotate all implementation classes using @Component.
4. Inject the required implementation into InsuranceController using @Autowired and
@Qualifier.
5. Display the selected insurance policy details.
6. Configure the application using Spring Annotation-based Configuration.
Expected Output: Display details of the selected insurance policy based on the @Qualifier
value.
*/

package Assignment1Qualifier;

public interface InsuranceService {
	void getInsuranceDetails();
}
