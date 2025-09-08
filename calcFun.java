/*
Simple Calculator using Functions
Write separate functions:

add(int a, int b)
subtract(int a, int b)
multiply(int a, int b)
divide(int a, int b)
Call them based on user choice.
*/
import java.util.*;
public class calcFun
{
	public static int add(int a, int b)
	{
		return a+b;
	}
	
	public static int subtract(int a, int b)
	{
		return a-b;
	}
	
	public static int multiply(int a, int b)
	{
		return a*b;
	}
	
	public static int divide(int a, int b)
	{
		return a/b;
	}
	
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.printf("1.add\n2.subtract\n3.multiply\n4.divide\n");
		
		System.out.println("Enter the value of a & b");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		System.out.println("enter the choice");
		int ch = sc.nextInt();
	
		switch(ch)
		{
			case 1:
				int Add = add(a, b);
				System.out.println(Add);
				break;
				
			case 2:
				int subtract = subtract(a, b);
				System.out.println(subtract);
				break;
				
			case 3:
				int multiply = multiply(a, b);
				System.out.println(multiply);
				break;
				
			case 4:
				int divide = divide(a, b);
				System.out.println(divide);
				break;
				
			default:
				System.out.println("error");
			
		}
	}
}