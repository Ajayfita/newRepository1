package Demo;

import org.testng.annotations.Test;

public class Day6 {

	
	
	@Test
	public void method2()
	{
		
		
		System.out.println( "Day6  method2");
	}
	
	
	@Test
	public void method1()
	{
		
		
		System.out.println(" Day6  method1");
	}
	
	@Test(groups = {"Sanity"})
	public void method3()
	{
		
		
		System.out.println("Day6  method3");
	}
	
	@Test(groups = {"Sanity"})
	public void method4()
	{
		
		
		System.out.println("Day6  method4");
	}
	
	
	
	
	// create by ajay--
	@Test
	public void newMethodImplementation()
	{
		
		
		// Expected message from the requirement
		String expMsg ="Invalid email address";
		
		// Actual message ==>  take from the UI--->  Selenium method
		String actMsg ="Invalid email addres";
		
		
		Assert.assertEquals(expMsg, actMsg);
		
		
	}


}
