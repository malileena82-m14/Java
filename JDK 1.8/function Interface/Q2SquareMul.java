/*WAP to calculate square of 10 and multiply it by 100*/
/*
import java.util.function.*;
import java.util.*;
class Q2SquareMul
{
	public static void main(String x[])
	{
		Function<Integer,Integer>sq = new Function<Integer,Integer>(){
			public Integer apply(Integer val)
			{
				return val*val;
			}
		};
		Function<Integer,Integer>mul = new Function<Integer,Integer>(){
			public Integer apply(Integer res)
			{
				return res*100;
			}
		};
		Function<Integer,Integer> funResult = sq.andThen(mul);
		Integer result = funResult.apply(10);
		System.out.println("Final result is "+result);
	}
}
*/

import java.util.function.*;
import java.util.*;
class Q2SquareMul
{
	public static void main(String x[])
	{
	   System.out.println("Final result is "+((Function<Integer,Integer>)(Integer val)->val*val).andThen((Function<Integer,Integer>)(Integer res)->res*100).apply(10));
	}
}