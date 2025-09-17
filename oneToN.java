//Write a program to print numbers from 1 to n using recursion.
import java.util.*;
public class oneToN
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the target value");
		int n = sc.nextInt();
		int result = oneToN(1, n);
		System.out.println(result);
	}
	public static int oneToN(int one, int n)
	{
		if(one < n){
			System.out.println(one);
			return oneToN(one+1, n);
		}
		return n;
		
	}
}

