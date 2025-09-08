/*
Find Smallest Element in an Array


Write a function findMin(int arr[]) that returns the smallest element in the array.


Call it from main().
*/
import java.util.*;
public class minArrFun
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int n[] = new int[5];
		System.out.println("Enter the values of array");
		for(int i = 0; i<n.length; i++)
		{
			n[i] = sc.nextInt();
		}
		int res = findMin(n);
		System.out.println(res +" is minimum");
	}
	
	public static int findMin(int arr[])
	{	
		int min =arr[0];
		for(int i= 0; i<arr.length; i++)
		{
			if(arr[i] < min)
			{
				min = arr[i];
			}
		}
		return min;
	}
}