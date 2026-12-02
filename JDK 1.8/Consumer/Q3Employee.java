/*WAP to create employee class with field id,name,and salary and store 5 employee objects in list collection and fetch employee data*/

/*import java.util.function.*;
import java.util.*;
class Employee
{
	private int id;
	private String name;
	private int sal;
	
	Employee(int id,String name,int sal)
	{
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	public int getId()
	{
		return id;
	}
	public String getName()
	{
		return name;
	}
	public int getSal()
	{
		return sal;
	}
}
class Q3Employee
{
	public static void main(String x[])
	{
		List<Employee> list = Arrays.asList(new Employee(1,"ABC",10000),new Employee(2,"MNO",20000),new Employee(3,"PQR",30000));
		Consumer<Employee> c = new Consumer<Employee>()
		{
			public void accept(Employee e)
			{
				System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal());
			}
		};
		list.forEach(c);
	}
}*/

import java.util.function.*;
import java.util.*;
class Employee
{
	private int id;
	private String name;
	private int sal;
	
	Employee(int id,String name,int sal)
	{
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	public int getId()
	{
		return id;
	}
	public String getName()
	{
		return name;
	}
	public int getSal()
	{
		return sal;
	}
}
class Q3Employee
{
	public static void main(String x[])
	{
	    Arrays.asList(new Employee(1,"ABC",10000),new Employee(2,"MNO",20000),new Employee(3,"PQR",30000))
		.forEach((Employee e)->System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal()));
	}
}