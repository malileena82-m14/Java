/*import java.util.*;
import java.util.function.*;
class Q2Test
{
	public static void main(String x[])
	{
		List<Integer> list = Arrays.asList(10,20,30,40,50);
		Consumer<Integer> c = new Consumer<Integer>();
		{
			public void accept(Integer val)
			{
				System.out.println(val);
			}
		}
		list.forEach(c);
	}
}*/

import java.util.*;
import java.util.function.*;
class Q2Test
{
	public static void main(String x[])
	{
		Arrays.asList(10,20,30,40,50).forEach((Integer val)->System.out.println(val));
	}
}