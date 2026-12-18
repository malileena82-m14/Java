/*Q5. Find First and Last Occurrence
Problem Statement: Given an ArrayList containing duplicate values, find the first and last occurrence of a specified element.
Input:
10 20 30 20 40 20 50
Search: 20
Output:
First Index: 1
Last Index: 5
*/

package BasicProgram;
import java.util.*;
public class Q5FirstLastOccurance {

	public static void main(String[] args) {
		ArrayList<Integer>a = new ArrayList<Integer>();
		Scanner xyz = new Scanner(System.in);
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(20);
		a.add(40);
		a.add(20);
		a.add(50);
		
		System.out.println("Enter Search Key");
		int skey=xyz.nextInt();
		/*for(Integer val : a)
		{
			if(skey==val)
			{
				break;
			}
		}*/
		System.out.println("First Index: "+a.indexOf(skey));
		System.out.println("Last Index: "+a.lastIndexOf(skey));
	}

}
