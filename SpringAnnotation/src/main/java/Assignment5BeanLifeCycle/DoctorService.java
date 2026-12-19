/*Topic 3: Spring Bean Life Cycle
Assignment 5: Hospital Management System
Scenario: A hospital application manages doctor information and initializes the doctor
management system whenever the application starts.
Requirements:
1. Create a class DoctorService.
2. Register it as a Spring Bean using @Component.
3. Implement the following methods:
o Constructor
o init() method using @PostConstruct
o destroy() method using @PreDestroy
o displayDoctorDetails() method
4. Use AnnotationConfigApplicationContext to initialize the Spring container.
5. Retrieve the DoctorService Bean.
6. Call the business method.
7. Close the Spring container and observe the destruction method.
Expected Output: Display the execution sequence of the constructor, initialization method,
business method and destruction method.
*/

package Assignment5BeanLifeCycle;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;


@Component("d")
public class DoctorService {
	public DoctorService()
	{
		System.out.println("I am Doctor");
	}
	
	@PostConstruct
	public void init()
	{
		System.out.println("I am Initialization");
	}
	
	 public void displayDoctorDetails()
	 {
	    System.out.println("Displaying Doctor Details");
	 }

	@PreDestroy
	public void destroy()
	{
		System.out.println("I am destroy");
	}
}
