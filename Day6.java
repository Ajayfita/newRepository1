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


}
