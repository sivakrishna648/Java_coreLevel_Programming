import java.util.Scanner;
class Count_factors 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number: ");
		int n = sc.nextInt();
		int count = 0;

		for (int i = 1;i<=n;i++)
		{
			if (n%i==0)
			{
				count++;
			}
		}
		System.out.println(count);
	}
}
