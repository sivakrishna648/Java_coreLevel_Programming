import java.util.Scanner;
class NextPrimeNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		for (int i = num+1; ;i++)
		{
			int n = i;
			int countf = 0;
			for (int j = 1;j<=n;j++)
			{
				if (n%j==0)
					countf++;
			}
			if (countf == 2)
				{
                    System.out.println(i + " is a next prime for "+num+"");
					break;
				}
		}
	}
}
