class A extends Thread 
{
    public void run()
	{
	  try{
	     for(int i=1; i<=5;  i++)
		 {
		     System.out.println("I is "+i);
			// Thread.sleep(1000);
		 }
	  }
	  catch(Exception ex)
	  { System.out.println("Error is  "+ex);
	  } 
	}
}
class B extends Thread 
{
   public void run()
   { try{
	     for(int i=1; i<=50;  i++)
		 {
		     System.out.println("J is "+i);
			// Thread.sleep(100);
		 }
	  }
	  catch(Exception ex)
	  { System.out.println("Error is  "+ex);
	  } 
   }
}
public class JoinApplication
{
     public static void main(String x[])throws Exception
	 {
	     A a1 =new A();
		  B b1=new B();
		 a1.start();
		a1.join();
		
		 b1.start();
		 b1.join();
	 }
}
