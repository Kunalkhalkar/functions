//Write a function to print the factors of a number.

import java.util.*;
public class factorsFun
{
	public static void fact(int n)
	{
		for(int i = 2; i<= n/2; i++)
		{
			if (n % i  == 0)
			{
				System.out.printf("%d \t", i);
			}
			
		}
	}	
	public static void main(String x[])
	{
		System.out.println("Enter the number");
		Scanner sc = new Scanner(System.in);
		int y= sc.nextInt();
		fact(y);
	}
}