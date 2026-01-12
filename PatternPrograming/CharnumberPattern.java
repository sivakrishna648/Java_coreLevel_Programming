import java.util.Scanner;
class CharnumberPattern 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of rows");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's");
		int col = sc.nextInt();
		char ch = 'a';
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=col;j++)
			{
				System.out.print(ch + " ");
			}
			ch++;
			System.out.println();
		}
	}
}
