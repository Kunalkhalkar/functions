/*
Check Even or Odd


Write a function isEven(int n) that returns true if the number is even, otherwise false.


Test the function with user input.
*/
import java.util.*;
public class EvenOddFun
{
	public static boolean isEven(int a)
	{
		if(a%2 == 0)
		return true;
		
		else
		return false;
		
	}
	
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number to check even or not");
		int a = sc.nextInt();
		boolean even = isEven(a);
		System.out.println(even);
	}
}