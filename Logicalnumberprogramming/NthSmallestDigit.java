
import java.util.Scanner;
class NthSmallestDigit 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		System.out.println("Enter any n value..");
		int n = sc.nextInt();
		int count = 0;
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
				System.out.println(i+ " is the Nth Smallest Number");
				break;
            }
		}
		if (count<n)
		{
			System.out.println("no Nth Smallest digit");
		}
	}
}
