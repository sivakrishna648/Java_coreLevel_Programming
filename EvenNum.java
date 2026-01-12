import java.util.Scanner;
class EvenNum 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your m value: ");
			int m = sc.nextInt();
        System.out.print("Enter your n value: ");
			int n = sc.nextInt();
        System.out.println("The Even numbers between "+m+"to"+n+"=");

		for (int i= m;i<=n;i++)
		{
			if (i%2==0)
			{
				System.out.println(i);
			}
		}
	}
}
