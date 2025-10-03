package testngFeatures;

import org.testng.annotations.Test;

public class GroupingSecondClass {
	
	@Test(groups = "group 2")
	public void method1() {
		System.out.println("Method 1 in Second Class");
	}
	
	@Test(groups = "group 2")
	public void method2() {
		System.out.println("Method 2 in Second Class");
	}
	
	@Test(groups = "group 1")
	public void method3() {
		System.out.println("Method 3 in Second Class");
	}
	
	@Test(groups = "group 1")
	public void method4() {
		System.out.println("Method 4 in Second Class");
	}
	

}
