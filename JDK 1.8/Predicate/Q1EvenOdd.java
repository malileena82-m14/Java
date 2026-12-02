/*Check even or odd

import java.util.function.*;
import java.util.*;
class Q1EvenOdd
{
	public static void main(String x[])
	{
		Predicate<Integer> p = new Predicate<Integer>()
		{
			public boolean test(Integer val)
			{
				return val%2==0;
			}
		};
		boolean result = p.test(10);
		if(result)
		{
			System.out.println("Number is Even");
		}
		else
		{
			System.out.println("Number is Odd");
		}
	}
}*/

import java.util.function.*;
import java.util.*;
class Q1EvenOdd
{
	public static void main(String x[])
	{ 
		System.out.println((((Predicate<Integer>)(Integer val)->val%2==0?true:false).test(16))?"Even":"Odd");
	}
}