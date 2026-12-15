package Demo;

import org.testng.annotations.Test;

public class Day4 {

	
	
	@Test
	public void method2()
	{
		
		
		System.out.println( "Day4  method2");
	}
	
	
	@Test(groups = {"Sanity"})
	public void method1()
	{
		
		
		System.out.println(" Day4  method1");
	}
	
	@Test
	public void method3()
	{
		
		
		System.out.println("Day4  method3");
	}
	
	@Test(groups = {"Sanity"})
	public void method4()
	{
		
		
		System.out.println("Day4  method4");
	}



}
