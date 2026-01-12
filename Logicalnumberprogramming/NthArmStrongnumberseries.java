
import java.util.Scanner;
class NthArmStrongnumberseries
{
	public static int count(int num)
	{
		int count = 0;
		while (num>0)
		{
			num = num/10;
			count++;
		}
		return count;
	}
	public static boolean Armstrong(int num)
	{
		int sum = 0;
		int count = count(num);
		int temp = num;
		while (num>0)
		{

			int expo = 1;
			int ld = num%10;
			for (int i = 1;i<=count;i++)
			{
               expo = expo * ld;
			}
			sum = sum + expo;
			num = num/10;
		}
		return sum == temp;
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter nth value..");
		int n = sc.nextInt();
		int countArmstrong = 0;
		for (int i = 1; ;i++)
		{
			int num = i;

			if (Armstrong(num))
			{
                countArmstrong++;
			}
			if (countArmstrong == n)
			{
				System.out.println(num);
				break;
			}
		}
	}
}
