import java.util.Scanner;
class ProductofNumbers 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of m: ");
			int m = sc.nextInt();
		System.out.print("Enter the value of n: ");
			int n = sc.nextInt();
		
		int prod = 1;
		for (int i = m;i<=n;i++)
		{
			prod = prod*i;
		}
		System.out.println("The product of values"+m+"to"+n+"=" +prod);
	}
}
