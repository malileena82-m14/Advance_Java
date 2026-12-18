package Assignment4Primary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("pc")
public class ProductionController {
	@Autowired
	ProductionService pr;
	
	public void show()
	{
		pr.product();
	}
}
