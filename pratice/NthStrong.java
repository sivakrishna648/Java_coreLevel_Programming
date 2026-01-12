import java.util.Scanner;
class NthStrong 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value..");
		int n = sc.nextInt();
		int countStrong = 0;
		for (int i = 1; ;i++)
		{
			int num = i;
			int temp = num;
			int sum = 0;
			while (num>0)
			{
				int expo = 1;
				int ld = num%10;
				for (int j = 1;j<=ld;j++)
				{
					expo = expo * j;
				}
				sum = sum + expo;
				num = num/10;
			}
			if (temp == sum)
			{
               countStrong++;
               System.out.print(i+ " ");
			}
			if (countStrong == n)
			{
				break;
			}
		}
		System.out.println();
	}
}
