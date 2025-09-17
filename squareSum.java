//17. Write a program to find the sum of squares of first n natural numbers using recursion.
import java.util.*;
public class squareSum
{
	public static void main(String x[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int res = naturalSQSum(n, 0);
		System.out.println(res);
	}
	public static int naturalSQSum(int n, int sum)
	{
		if(n == 0)
			return sum;
		sum += (n*n);
		return naturalSQSum(n-1, sum);
	}
}

