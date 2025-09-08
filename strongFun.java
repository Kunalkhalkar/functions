//Write a function to check if a number is a strong number (sum of factorial of digits = number).
import java.util.*;
public class strongFun
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int y = sc.nextInt();
		boolean res = isStrong(y);
		System.out.println(res);
	}
	
	public static boolean isStrong(int n)
	{
		int sumFact = 0, sum = 1;
		int digit, temp =n ;
		while(n != 0)
		{
			digit = n%10;
			sum = 1;
			for(int i = 1; i<= digit; i++)
			{
				sum *= i;  
			}
			sumFact += sum;
			n/=10;
		}
		n = temp;
		System.out.println(sumFact);
		if(n == sumFact)
			return true;
		
		return false;
	}
}