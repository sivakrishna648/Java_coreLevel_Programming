import java.util.Scanner;
class Factorial_of_even_digits 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number...");
		int num = sc.nextInt();

		while (num>0)
		{
			int ld = num%10;
			int prod = 1;
			if(ld%2==0)
			{
				for (int i = 1;i<=ld;i++)
				{
					prod = prod * i;
				}
				System.out.println(prod);
			}
			num = num/10;
		}
	}
}
