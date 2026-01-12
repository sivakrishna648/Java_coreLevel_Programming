import java.util.Scanner;
class exponential_of_odd_count_even_Digits 
{
	public static int countofevendigits(int num)
	{
		int count = 0;

		while (num>0)
		{
		  int ld = num%10;
		  if (ld%2==0)
		  {
			  count++;
		  }
		  num = num/10;
		}
		return count;
	}
	public static int odddigits(int count,int num)
	{
		int sum = 0;
		while (num>0)
		{
			int expo = 1;
			int ld = num%10;
			if (ld%2!=0)
			{
				for (int i = 1;i<=count;i++)
				{
					expo = expo * ld;

				}
				sum = sum + expo;

			}
			num = num/10;
		}
		return sum;
	}

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any Number..");
		int num = sc.nextInt();
		int count = countofevendigits(num);
		System.out.println("count of even digits "+count);
		int sum = odddigits(count,num);
		System.out.println("sum of exponential digits "+sum);


	}
}
