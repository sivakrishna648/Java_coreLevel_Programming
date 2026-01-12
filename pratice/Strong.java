import java.util.Scanner;
class Strong 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int temp = num;
		int sum = 0;
		while (num>0)
		{
			int expo = 1;
			int ld = num%10;
			for (int i = 1;i<=ld;i++)
			{
				expo = expo * i;

			}
			num = num/10;
			sum = sum + expo;
		}
		if (temp == sum)
		{
			System.out.println(temp+" is a strong number");
		}
		else
		{
			System.out.println(temp+" is not 1a strong number");
		}

	}
}
