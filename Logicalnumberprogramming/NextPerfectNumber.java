
import java.util.Scanner;
class NextPerfectNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter anhy number");
		int num = sc.nextInt();
		for (int i = num+1; ;i++)
		{
			int n = i;
			int sum = 0;
			for (int j = 1;j<n;j++)
			{
				if (n%j==0)
				sum = sum + j;
			}
			if (n == sum)
			{
				System.out.println(i+ " is a next Perfect Number"+num);
			}
		}
	}
}
