/*WAP count total vowels in a String
input : eduation
output: Total Vowel are : 5*/

import java.util.*;
class StringVowel
{
	public static void main(String x[])
	{
		Scanner xyz = new Scanner(System.in);
		System.out.println("Enter Vowel");
		String s = xyz.nextLine();
		
		int count =0;
		for(int i=0;i<s.length();i++)
		{
			char ch = s.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
			{
				count++;
			}
		}
		System.out.println("Total Vowel Are : "+count);
	}
}