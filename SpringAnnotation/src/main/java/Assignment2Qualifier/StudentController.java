package Assignment2Qualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("s")
public class StudentController {
	@Autowired
	@Qualifier("Hybrid")
	TeachingService teaching;
	
	public void Display()
	{
		this.teaching = teaching;
	}
	public void show()
	{
		teaching.getTeachingDetails();
	}
}
