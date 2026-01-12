import java.util.Scanner;
class Strongnumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int num = sc.nextInt();
		int sum = 0;
		int temp = num;
		while (num>0)
		{
			int fact = 1;
			int ld = num%10;
			for (int i = 1;i<=ld;i++)
			{
				fact = fact * i;
			}
			num = num/10;
			sum = sum+fact;
		}
		System.out.println("sum of factorial is"+sum);
		if (temp == sum)
		{
           System.out.println("is a strong number");
		}
		else
		{
            System.out.println("is not a strong number");
		}
	}
}
