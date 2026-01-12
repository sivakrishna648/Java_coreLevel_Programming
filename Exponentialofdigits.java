import java.util.Scanner;
class Exponentialofdigits
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("ENTER THE NUM VALUE: ");
		int num = sc.nextInt();
		System.out.print("ENTER THE N VALUE: ");
        int n = sc.nextInt();

		while (num>0)
		{
			int expo = 1;
			int ld = num%10;
			for (int i = 1;i<=n;i++)
			{
				expo = expo*ld;
			}
			System.out.println("Exponential to the power of"+ld+"=" +expo);
			num = num/10;
		}
	}
}