/*Assignment 6: Hotel Management System
Scenario: A hotel management application manages room booking services. Whenever the
application starts, the booking service should initialize its required resources.
Requirements:
1. Create a class RoomBookingService.
2. Register it as a Spring Bean.
3. Implement bean lifecycle methods using:
o @PostConstruct
o @PreDestroy
4. Create methods to:
o Initialize room availability.
o Display available rooms.
o Book a room.
o Release resources when the container closes.
5. Use Spring Annotation Configuration.
6. Display the complete Bean lifecycle execution sequence.
Expected Output: Students should understand how Spring initializes and destroys Beans
automatically.*/
package Assignment6HotelManagement;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("r")
public class RoomBookingService {
	@PostConstruct
	public void init()
	{
		System.out.println("Initialize room availability");
	}

	public void DisplayRoom() 
	{
		System.out.println("Display Available room");
	}

	public void bookRoom() 
	{
		System.out.println("Room Booked Successfully");
	}

	@PreDestroy
	public void destroy() 
	{
		System.out.println("Release booking resources");
	}
}
