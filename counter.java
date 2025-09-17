//Write a program to count the number of digits in a given number using recursion.
import java.util.*;
public class counter
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int count = countDigit(n, 0);
		System.out.println("count is "+count);
	}
	public static int countDigit(int n, int count)
	{
		if(n == 0)
			return count;
		return countDigit(n/10, count+1);
	}
}

