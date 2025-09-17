//Write a program to find the product of digits of a given number using recursion.
import java.util.*;
public class product
{
	public static void main(String x[])
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int res = findProduct(n, 1);
		System.out.println(res);
	}
	
	public static int findProduct(int n , int mul)
	{
		if(n == 0)
		{return mul;
		}
		
		int digit = n%10;
		mul *= digit;
		return findProduct(n/10, mul);
	}
}