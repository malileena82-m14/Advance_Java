/*Assignment 2: Education Management System
Scenario: An educational institute provides different modes of teaching, such as Online
Teaching, Offline Teaching and Hybrid Teaching.
Requirements:
1. Create an interface TeachingService.
2. Implement three classes:
o OnlineTeachingService
o OfflineTeachingService
o HybridTeachingService
3. Register all classes as Spring Beans.

4. Use @Qualifier to inject a specific teaching service into StudentController.
5. Display the teaching mode and its details.
Expected Output: Select and display the required teaching mode using @Qualifier.
*/

package Assignment2Qualifier;

public interface TeachingService {
	void getTeachingDetails();
}
