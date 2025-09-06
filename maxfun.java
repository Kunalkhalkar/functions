/*
Find Maximum of Two Numbers


Write a function findMax(int a, int b) that returns the maximum of two numbers.


Call this function in main() and print the result.
*/
import java.util.*;
public class maxfun
{
	public static int findMax(int a, int b)
	{
		if(a < b)
		return b;
		
		else
		return a;
	}
	
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of a and b");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int max = findMax(a, b);
		System.out.println(max+ " is greater");
		
		
	}
	
}