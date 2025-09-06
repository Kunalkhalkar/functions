/*
Calculate Factorial


Write a function factorial(int n) that returns the factorial of a given number.


Call it from main() and display the factorial.
*/
import java.util.*;
public class FactFun
{
	public static int factorial(int a)
	{
		int fact = 1;
		for(int i= 1; i<=a; i++)
		{
			fact = i * fact; 
		}
		return fact;
	}
	
	public static void main(String x[])
	{
		System.out.println("Enter the number to calculate function");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int fact = factorial(n);
		System.out.println(fact);
	}
}