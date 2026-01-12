import java.util.Scanner;
class Xylemandphloemnthser 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n value..");
		int n = sc.nextInt();
		int countXylemphloem = 0;
		for (int i = 1; ;i++)
		{
			int num = i;
			int sumex = 0;
			int sumean = 0;
			int temp = num;
			int lastdigit = num%10;
			num = num/10;

			while (num>9)
			{
				int ld = num%10;
				sumean = sumean + ld;
				num = num/10;
			}
			sumex = num + lastdigit;
			if (sumex == sumean)
			{
                   countXylemphloem++;
				   System.out.print(i+ " ");
			}
			if (countXylemphloem == n)
			{
				break;
			}
		}
		System.out.println();
	}
}
