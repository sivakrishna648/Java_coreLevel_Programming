import java.util.Scanner;
class DisariumNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number.");
		int num = sc.nextInt();
		int temp = num;
		int temp1 = num;
		int count = 0;
		while (num>0)
		{
			num = num/10;
			count++;
		}
		int sum = 0;
		while (temp > 0)
		{
			int expo = 1;
			int ld = temp%10;
			for (int i = 1;i<=count;i++)
			{
				expo = expo * ld;
			}
			count--;
			sum = sum + expo;
			temp = temp/10;
		}
		if (temp1 == sum)
		{
			System.out.println("number is a disarium");
		}
	}
}
