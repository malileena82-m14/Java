/*WAP to create collection and store 10 values in it and find only even values from collection*/
/*
import java.util.function.*;
import java.util.*;

class Q3EvenValues
{
	public static void main(String x[])
	{
		List<Integer> list = List.of(1,2,4,6,7,9,12,14,16,19);
		Predicate<Integer> p1 = new Predicate<Integer>(){
			public boolean test(Integer val)
			{
				return val%2==0;
			}
		};
		
		Consumer<Integer> c = new Consumer<Integer>(){
			public void accept(Integer val)
			{
				if(p1.test(val))
				{
					System.out.println(val);
				}
			}
		};
		list.forEach(c);
	}
}
*/

import java.util.function.*;
import java.util.*;

class Q3EvenValues
{
	public static void main(String x[])
	{
		List.of(1,2,4,6,7,9,12,14,16,19).forEach((Integer val1)->{
				if(((Predicate<Integer>)(Integer val)->val%2==0).test(val1))
				{
					System.out.print("\t"+val1);
				}
		});
	}
}