package testngFeatures;

import org.testng.annotations.Test;

public class GroupingFirstClass {
	
	@Test(groups = "group 1")
	public void method1() {
		System.out.println("Method 1 in First Class");
	}
	
	@Test(groups = "group 1")
	public void method2() {
		System.out.println("Method 2 in First Class");
	}
	
	@Test(groups = "groups 2")
	public void method3() {
		System.out.println("Method 3 in First Class");
	}
	
	@Test(groups = "group 2")
	public void method4() {
		System.out.println("Method 4 in First Class");
	}

}
