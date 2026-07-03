package com.bridge;
import org.junit.Test;
import org.junit.Assert;
class UserValidator
{
	public boolean validate(String name)
	{
		return name.matches("^[A-Z][a-z]{2,}");
	}
}
public class Testing 
{
	@Test
	public void givenFirst_ShouldReturnTrue()
	{
		UserValidator validator = new UserValidator();
		boolean result=validator.validate("Naresh");
		Assert.assertTrue(result);
	}
}
