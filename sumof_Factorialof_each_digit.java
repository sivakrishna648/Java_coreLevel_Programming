import java.util.Scanner;
class sumof_Factorialof_each_digit 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter any number..");
		int num = sc.nextInt();
		int sum = 0;
		while (num>0)
		{
			int prod = 1;
			int ld = num%10;
			for (int i= 1;i<=ld;i++)
			{
               prod = prod*i;
			}
			sum = sum + prod;
			num = num/10;
		}
		System.out.println("sum of factorial of"+sum);
	}
}
