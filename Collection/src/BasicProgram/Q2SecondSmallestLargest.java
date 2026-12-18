/*Q2. Find the Second Largest Element
Problem Statement: Given an ArrayList of integers, find the second-largest distinct element without using built-in sorting methods.
Input:
10 50 30 80 60 80
Output:
Second Largest: 60
*/

package BasicProgram;
import java.util.*;
public class Q2SecondSmallestLargest {

	public static void main(String[] args) {
		ArrayList<Integer> a = new ArrayList<Integer>();
		Scanner xyz = new Scanner(System.in);
		System.out.println("Enter Size");
		int size = xyz.nextInt();
		System.out.println("Enter Elements : ");
		for(int i=0;i<size;i++)
		{
			int num = xyz.nextInt();
			a.add(num);
		}
		
		int max = 0;
		int smax= 0;
		
		for(Integer val : a)
		{
			if(max<val)
			{
				smax = max;
				max = val;
			}
			else if(smax<val && max!=val)
			{
				smax = val;
			}
		}
		System.out.println("Second Largest Number : "+smax);
	}

}
