
import java.util.Scanner;
class NextArmstrongnumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number...");
		int  num = sc.nextInt();
		for (int i = num+1; ;i++)
		{
			int n = i;
			int temp = i
			int count = 0;
			while (n>0)
			{
				int ld = n%10;
				count++;
				n = n/10;
			}
			int sum = 0;
			while (temp>0)
			{
				int expo = 1;
				int ld = temp%10;
				for (int j = 1;j<=count;j++)
				{
					expo = expo * ld;
				}
				sum = sum + expo;
				temp = temp/10;
			}
			if (sum == i)
			{
                 System.out.println(i+" is a next ArmStrong Number"+num);
				 break;
			}
		}
	}
}
