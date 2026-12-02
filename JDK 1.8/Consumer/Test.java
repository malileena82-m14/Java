import java.util.*;
import java.util.function.*;
class Test
{
	public static void main(String x[])
	{
		Consumer<Integer> c = val->System.out.println("Square is "+(val*val));
		c.accept(10);
	}
}