//Write a function to find the sum of first n natural numbers.
import java.util.*;
public class natFun
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n");
		int n = sc.nextInt();
		if(n < 0)
			System.out.println("enter positive number");
		else
		naturalNum(n);
	}
	public static void naturalNum(int n)
	{	
		int sum = 0;
		for(int i = 1; i<=n; i++)
		{
			sum +=i; 
		}
		System.out.printf("\n%d",sum);
	}
}