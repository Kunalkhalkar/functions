//wap to take i/p of base and index find the power 
import java.util.*;
public class fun3
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the base and index");
		int base = sc.nextInt();
		int index = sc.nextInt();
		int result = power(base, index, 1);
		System.out.println(result);
	}
	
	public static int power(int base, int index, int powers)
	{
		while(index!=0)
		{
			powers = powers * base; 
			index--;
		}
		return powers;
	}
}