/*Q1. Remove Duplicate Elements
Problem Statement: Given a Vector containing integer elements, remove all duplicate elements while maintaining the original insertion order.
Input:
10 20 30 10 40 20 50
Output:
10 20 30 40 50
Constraint: Do not change the original order of unique elements.
*/
package BasicProgram;
import java.util.*;
public class Q1removeDublicate {

	public static void main(String[] args) {
		Vector<Integer> v = new Vector<Integer>();
		v.add(10);
		v.add(20);
		v.add(30);
		v.add(10);
		v.add(40);
		v.add(20);
		v.add(50);
		
		Vector<Integer> result = new Vector<Integer>();
		
		for(int i=0;i<v.size();i++)
		{
			if(!result.contains(v.get(i)))
			{
				result.add(v.get(i));
			}
		}
		System.out.println(result);
	}

}
