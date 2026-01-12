import java.util.Scanner;
class SumofNumbers 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of m: ");
		int m = sc.nextInt();
        System.out.print("Enter the value of n: ");
		int n = sc.nextInt();

		int sum = 0;
		for (int i = m;i<=n;i++)
		{
			sum = sum+i;
		}
		System.out.println("The sum of Numbers"+m+"to"+n+"=");
        System.out.println(sum);
 
	}
}
