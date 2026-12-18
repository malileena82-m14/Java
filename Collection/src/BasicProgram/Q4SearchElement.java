/*Q4. Search an Element
Problem Statement: Given an ArrayList and a search element, determine whether the element exists. If found, display its first index.
Input:
10 20 30 40 50
Search: 30
Output:
Element Found
Index: 2
*/

package BasicProgram;

import java.util.ArrayList;
import java.util.Scanner;

public class Q4SearchElement {

	public static void main(String[] args) {
		ArrayList<Integer> a = new ArrayList<Integer>();
		Scanner xyz = new Scanner(System.in);
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.add(50);
		
		System.out.println("Enter Search Key");
		int skey=xyz.nextInt();
		for(Integer val:a)
		{
			if(skey==val)
			{
				System.out.println("Element Found");
				break;
			}
		}
		System.out.println("Index : "+a.indexOf(skey));
	}

}
