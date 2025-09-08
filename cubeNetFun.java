//Write a function to find the sum of cubes of first n natural numbers.
import java.util.*;
public class cubeNatFun
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n");
		int n = sc.nextInt();
		cubeNat(n);
	}
	
	public static void cubeNat(int n)
	{
		int cube =0;
		for(int i = 1; i<=n; i++)
		{
			cube += (i * i * i);
		}
		System.out.println("Addition of cube is : "+cube);
	}

}