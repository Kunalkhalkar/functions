//Write a function to find the sum of squares of first n natural numbers.
import java.util.*;
public class squareNat
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n");
		int n = sc.nextInt();
		sumSquareNatural(n);

	}
	public static void sumSquareNatural(int n)
	{
		int square = 0;
		for(int i = 1; i <= n; i++)
		{
			square += i*i;
		}
		System.out.println("addition of Square is : "+square);
	}
}