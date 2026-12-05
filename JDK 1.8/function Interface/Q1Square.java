/*WAP to accept a number as input and calculate its square and return it using a function intereface*/
/*
import java.util.function.*;
import java.util.*;
class Q1Square
{
	public static void main(String x[])
	{
		Function<Integer,Integer> f = new Function<Integer,Integer>(){
			public Integer apply(Integer val)
			{
				return val*val;
			}
		};
		Integer result = f.apply(10);
		System.out.println("Square is "+result);
	}
}
*/

import java.util.function.*;
import java.util.*;
class Q1Square
{
	public static void main(String x[])
	{		
		System.out.println("Square is "+((Function<Integer,Integer>)(Integer val)->val*val).apply(10));
	}
}