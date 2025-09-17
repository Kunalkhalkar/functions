//20. Write a program to calculate the sum of all multiples of 3 or 5 up to n using recursion.
import java.util.*;
public class calcMultiple
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the the number");
		int n = sc.nextInt();
		int res = sumOfMultiple(n, 0);
		System.out.println("sum is : "+res);
	}
	public static int sumOfMultiple(int n, int sum)
	{
		if (n==0)
			return sum;
			
	if (n % 5 == 0 || n % 3 == 0)
		{	sum = sum + n ;
		}
		return sumOfMultiple(n-1, sum);
		
	}
}
