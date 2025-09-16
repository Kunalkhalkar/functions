//Write a function to count the number of digits in a given number.
import java.util.*;
public class counFun
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		if(n == 0)
			System.out.println("0 is not considered"); // this logic also we can use
		else
		{
			int res = count(n);
			System.out.println("count of digits is : "+res);
		}
	}
	public static int count(int n)
	{
		//if(n==0)
		//	return 1;// this is optional beacuase '0' is also an integer
		
		int count = 0;
		while(n!=0)
		{
			count++;
			n/=10;
		}
		return count;
	}
}

