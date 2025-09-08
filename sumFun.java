/*
Write a function to find the sum of digits of a given number.
*/
import java.util.*;
public class sumFun
{
	public static int sum(int n)
	{
		int digit = 0;
		int sum = 0;
		while(n != 0)
		{
			digit = n%10;
			sum += digit;
			n/=10;
		}
		return sum;
	}
	
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int y = sc.nextInt();
		int res = sum(y);
		System.out.println(res);
	}
}