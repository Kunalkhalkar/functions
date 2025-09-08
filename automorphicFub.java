//Write a function to check if a number is an automorphic number (last digits = square of number).
import java.util.*;
public class automorphicFub
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		isAutomorphic(n);
	}
	public static void isAutomorphic(int n)
	{
		int count = 0;
		int square = n * n,digit, temp = n;
		while(n != 0)
		{
			digit = n%10;
			count++;
			n/=10;
		}
		
		int power =(int)Math.pow(10, count);
		digit = square % power;
		n = temp;
		if(digit == n)
		{
			System.out.println("number is automorphic");
		}else
			System.out.println("number is not automorphic");
			
		// while(count != 0)
		// {
			// digit = square % 10;
			// dec = digit  
			// square/=10;
			// count--;
		// }
	}	
}