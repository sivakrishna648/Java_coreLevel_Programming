import java.util.Scanner;
class ProductofFactors 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value: ");
		int s = sc.nextInt();

		int prod = 1;

		for (int i = 1;i<=s;i++)
		{
			if (s%i==0)
			{
				prod=prod*i;
			}
		}
		System.out.println("The product of factors"+s+"=" +prod);
	}
}
