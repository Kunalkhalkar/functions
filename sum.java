//Write a program to calculate the sum of digits of a given number using recursion.
import java.util.*;
public class sum
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n");
		int n = sc.nextInt();
		int res = sumOfDigit(n, 0);
		System.out.println(res);
	}
	public static int sumOfDigit(int n, int sum)
	{
		if(n ==0)
		{
		return sum;
		}
		
		int digit;
		digit = n % 10;
		sum = sum + digit;
		return sumOfDigit(n/10, sum);
	} 
	
}