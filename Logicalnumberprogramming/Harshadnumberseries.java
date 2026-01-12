import java.util.Scanner;
class Harshadnumberseries 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the n term value..");
		int n = sc.nextInt();
		int countHarshad = 0;

		for (int i = 1; ;i++)
		{
			int num = i;
			int temp = num;
			int sum = 0;
			while (num>0)
			{
				int ld = num%10;
				sum = sum + ld;
				num = num/10;
			}
			if (temp % sum == 0)
			{
				 countHarshad++;
				 System.out.print(temp+ " ");
			}
			if (countHarshad == n)
			{
				break;
			}
		}
		System.out.println();
	}
}
