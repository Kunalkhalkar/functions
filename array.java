/*
array i/p
*/
import java.util.*;
public class array
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5];
		System.out.println("Enter the array element");
		
		for(int i= 0; i<a.length; i++)
		{
			 a[i] = sc.nextInt();
		}
			System.out.println(Arrays.toString(a)); 

		// for(int i= 0; i<a.length; i++)
		// {
			// System.out.println(a[i]); 
		// }
		
		
	}
}