/*Assignment 4: Manufacturing Management System
Scenario: A manufacturing company produces different types of products, including Electronic
Products, Furniture and Automobile Parts.
Requirements:
1. Create an interface ProductionService.
2. Implement three classes:
o ElectronicProductionService
o FurnitureProductionService
o AutomobileProductionService
3. Register all implementation classes as Spring Beans.
4. Apply @Primary to ElectronicProductionService.
5. Inject ProductionService into ProductionController.
6. Display the selected production details.
7. Test the application by changing the @Primary annotation to another implementation.
Expected Output: Spring should inject the implementation marked with @Primary.
*/
package Assignment4Primary;

public interface ProductionService {
	void product();
}
