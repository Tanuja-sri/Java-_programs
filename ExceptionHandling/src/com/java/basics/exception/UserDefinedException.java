package com.java.basics.exception;

public class UserDefinedException {
	
	UserDefinedException()
	{
		System.out.println("Statement from user defined exception");
	}
	public void CheckStatus()
	{
		int deposit=10000;
		int withdraw = 20000;
		if(deposit>withdraw)
		{
			int balance = deposit-withdraw;
		}
		else
		{
			//try
			//{
			throw new InSufficientFundsException("Funds are not available");
			//}
			//catch(Exception e)
			//{
				//System.out.println(e);
			//}
		}
	}

}