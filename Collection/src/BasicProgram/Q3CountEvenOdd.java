/*Q3. Count Even and Odd Numbers
Problem Statement: Given a Vector of integers, count how many elements are even and how many are odd.
Input:
10 15 20 25 30 35 40
Output:
Even Count: 4
Odd Count: 3
*/

package BasicProgram;
import java.util.*;
public class Q3CountEvenOdd {

	public static void main(String[] args) {
		Vector<Integer>v = new Vector<Integer>();
		Scanner xyz = new Scanner(System.in);
		System.out.println("Enter Size");
		int size = xyz.nextInt();
		System.out.println("Enter Elements : ");
		for(int i=0;i<size;i++)
		{
			int num = xyz.nextInt();
			v.add(num);
		}
		int ecount=0;
		int ocount=0;
		for(Integer val :v)
		{
			if(val%2==0)
			{
				ecount++;
			}
			else
			{
				ocount++;
			}
		}
		System.out.println("Even Count : "+ecount);
		System.out.println("Odd Count : "+ocount);
	}

}
