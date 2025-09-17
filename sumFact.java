//19. Write a program to find the sum of factorials from 1 to n using recursion.
import java.util.*;
public class sumFact
{
	public static void main(String x[])
	{
		int addition = 0, finadd = 0;
		for(int i = 1; i<=5; i++)
		{
			addition = sumFactToN(i, 1);
			finadd += addition;
		}
		
		System.out.println(finadd);
	}
	
	public static int sumFactToN(int n, int sum)
	{
		if(n == 0)
		{
			return sum;
		}
		sum = n * sum;
		return sumFactToN(n-1, sum);
	}
}