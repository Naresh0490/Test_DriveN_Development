package com.bridge;
import org.junit.Test;
import org.junit.Assert;
class Calculator
{
	public boolean add(int a,int b)
	{
		return a+b==5;
	}
}

public class CalculatorTest 
{
	@Test
	public void givenTwoNumbers_WhenAdded_ShouldReturnSum()
	{
		Calculator calculator = new Calculator();
		boolean res =calculator.add(2,3);
		Assert.assertTrue(res);
	}
	
}
