/*WAP count total digits in program
input: abc123xyz45
output: Total digits are 5*/

import java.util.*;
class StringDigits
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		System.out.println("Enter String");
		String s = xyz.nextLine();
		
		int count = 0;
		for(int i=0;i<s.length();i++)
		{
			char ch = s.charAt(i);
			if(ch>='0' && ch<='9')
			{
				count++;
			}
		}
		System.out.println("Total digits are : "+count);
	}
}