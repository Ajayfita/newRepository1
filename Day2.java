package Demo;

import org.testng.annotations.Test;

public class Day2 {
	
	

	
	
	@Test(enabled = true)
	public void anyMethod()
	{
		
		
		System.out.println( "Day2  anyMethod");
	}
	
	
	@Test
	public void method1()
	{
		
		
		System.out.println(" Day2  method1");
	}
	
	@Test
	public void method3()
	{
		
		
		System.out.println("Day2  method3");
	}
	
	@Test(groups = {"Sanity"})
	public void method4()
	{
		
		
		System.out.println("Day2  method4");
	}



}
