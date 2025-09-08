//Write a function to check if a number is an Armstrong number.
import java.util.*;
public class armFun
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number to check armstrong");
		int y= sc.nextInt();
		int result = armStrong(y);
		if (result == y)
		System.out.println("number is armstrong "+ result);
		else
		System.out.println("number is not armstrong " +y);
	}
	
	public static int armStrong(int a)
	{
		int count = 0;
		int temp = a;
		while(a != 0)
		{
			++count;
			a/=10;
		}
		
		a= temp;
		int digit, sum =0;
		while(a != 0)
		{
			digit = a%10;
			sum += Math.pow(digit, count);
			a/=10;
		}
		return sum;
	}
}

