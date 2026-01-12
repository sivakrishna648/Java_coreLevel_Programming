import java.util.Scanner;
class OddNumbers 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your m value: ");
			int m = sc.nextInt();
        System.out.print("Enter your n value: ");
			int n = sc.nextInt();
        System.out.println("The odd numbers between "+n+"to"+m+"=");
		for (int i = n;i>=m;i--)
		{
			if (i%2!=0)
			{
				System.out.println(i);
			}
		}
	}
}
