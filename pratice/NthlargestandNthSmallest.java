
import java.util.Scanner;
class NthlargestandNthSmallest 
{
	public static int Largestnum(int num,int n)
    {
		int count = 0;
		int largest = 0;
		for (int i = 9;i>=0;i--)
		{
			int temp = num;
			while (temp > 0)
			{
				int ld = temp%10;
				if (ld == i)
				{
					count++;
					break;
				}
				temp = temp/10;
			}
				if (count == n)
				{
					System.out.println(i);
					break;
				}
				
			}
			if (count<n)
			{
				System.out.println("no number found");
			}
		return largest;
	}
	public static int smallest(int num,int n)
	{
		int count = 0;
		int smallest  = 0;
		for (int i = 0;i<=9;i++)
		{
			int temp = num;
			while (temp>0)
			{
				int ld = temp%10;
				if (ld == i)
				{
					count++;
					break;
				}
				temp = temp/10;
			}
			if (count == n)
			{
				System.out.println(i);
				break;
			}
		}
		if (count < n)
		{
			System.out.println("number not found");
		}
	   return smallest;
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		System.out.println("Enter n number");
		int n = sc.nextInt();
		Largestnum(num,n);
		smallest(num,n);
	}
}
