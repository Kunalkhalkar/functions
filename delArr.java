//Write a to remove duplicates using two pointer
public class delArr1
{
	public static void main(String x[])
	{
		int a[] = {10,10,10,20,20,30,30};
		for(int i = 0, j=1; j<a.length; i++,j++)
		{
			if(a[i] != a[j])
			{
				System.out.printf("%d\t",a[i]);
			}
			
			if(a[i] != a[j] && j == (a.length - 1))
			{
				System.out.printf("%d\t",a[j]);
			}
			else if(a[i] == a[j] && j == (a.length - 1))
			{
				System.out.printf("%d\t",a[j]);
			}
			else 
			{
				continue;
			}
		}
	}
}