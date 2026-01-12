import java.util.Scanner;
class Exponentialofdigits
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("ENTER THE X VALUE: ");
		int num = sc.nextInt();
		System.out.print("ENTER THE N VALUE: ");
        int n = sc.nextInt();

		while (num>0)
		{
			int expo = 1;
			int ld = num%10;
			for (int i = 1;i<=ld;i++)
			{
				expo = ld*n;
			}
			System.out.println("Exponential of"+num+"to the power of"+n+"=" +expo);
		}