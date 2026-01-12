
import java.util.Scanner;
class nthneion 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value..");
		int n = sc.nextInt();
		int countneion = 0;
		for (int i = 1; ;i++)
		{
			int num = i;
			int temp = num;
			int sqrt = num * num;
			int sum = 0;
			while (sqrt>0)
			{
				int ld = sqrt%10;
				sum = sum + ld;
				sqrt= sqrt/10;
			}
			if (temp == sum)
			{
                       countneion++;
					   System.out.println(temp+ " ");
			}
			if (countneion == n)
			{
				break;
			}
		}
		System.out.println();
	}
}
