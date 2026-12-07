/*WAP to count total numbers of character in a given string .Accept a string from the user and calculate the 
total number of characters present in it(including space) 
input : Enter String:- Hello World 
output: total charactes are: 11*/

import java.util.*;
class StringCount
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		System.out.println("Enter a String");
		String s = xyz.nextLine();
		
		//int count = 0;
		//for(int i=0;i<s.length();i++)
		//{
		//	count++;
		//}
		//System.out.println("total charactes are: "+count);
		
		//using the length method
		/*int count = s.length();
		System.out.println("total charactes are: "+count);
		*/
		
		// toCharArray
		char ch[] = s.toCharArray();
		int count = 0;
		for(int i=0;i<ch.length;i++)
		{
			count++;
		}
		System.out.println("total charactes are: "+count);
	}
}