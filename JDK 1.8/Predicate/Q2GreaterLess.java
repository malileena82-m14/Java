/*WAP to compare value greater than equal 10 and less than equal 100 using predict*/
/*
import java.util.function.*;
import java.util.*;
class Q2GreaterLess
{
	public static void main(String x[])
	{
		Predicate<Integer> p1 = new Predicate<Integer>()
		{
			public boolean test(Integer valFirst)
			{
				return valFirst>=10;
			}
		};
		Predicate<Integer> p2 = new Predicate<Integer>()
		{
			public boolean test(Integer valSecond)
			{
				return valSecond<=20;
			}
		};
		
		Predicate<Integer> p3 = p1.and(p2);
		boolean result = p3.test(12);
		if(result)
		{
			System.out.println("Value is greater than of 10 and less than of 20");
		}
		else
		{
			System.out.println("Value is less than of 10 and greater than of 20");
		}
	}
}
*/

import java.util.function.*;
import java.util.*;
class Q2GreaterLess
{
	public static void main(String x[])
	{	
		System.out.println((((Predicate<Integer>)((Predicate<Integer>)(Integer valFirst)->valFirst>=10)
							.and(((Predicate<Integer>)(Integer valSecond)->valSecond<=20))).test(12))
							?"Value is greater than of 10 and less than of 20":"Value is less than of 10 and greater than of 20");
	}
}