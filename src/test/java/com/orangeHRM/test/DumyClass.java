package com.orangeHRM.test;

import org.testng.annotations.Test;
import com.orangeHRM.base.BaseClass;

public class DumyClass extends BaseClass {
	
	@Test
	public void dummyTest()
	{
		String title = getDriver().getTitle();
		assert title.equals("OrangeHRM") : "Test Failed -Title not matching";
	}

}
