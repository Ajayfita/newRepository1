package Demo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Day7 {

	@Test
	public void method1()
	{
		
		
		// Expected message from the requirement
		String expMsg ="Invalid email address";
		
		// Actual message ==>  take from the UI--->  Selenium method
		String actMsg ="Invalid email addres";
		
		
		Assert.assertEquals(expMsg, actMsg);
		
		
	}
	
	
	
}
