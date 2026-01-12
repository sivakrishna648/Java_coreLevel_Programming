import java.util.Scanner;
class Nthprimenumberseries 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the nth prime number..");
		int n = sc.nextInt();
		int countprime = 0;
		for (int i = 1; ;i++)
		{
			int num = i;
			int count = 0;
			for (int j= 1;j<=num;j++)
			{
				if (num%j==0)
					count++;

			}
				if(count == 2)
				{
					countprime++;
				}
			if (countprime == n)
			{
				System.out.print("Nth prime number of a  " +n+ " = " +numfrfrr20538.);
				break;
			}
		}
		System.out.println();
	}
}
