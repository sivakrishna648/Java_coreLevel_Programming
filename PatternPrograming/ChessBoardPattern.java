/*

	1 0 1 0 1
	0 1 0 1 0
	1 0 1 0 1
	0 1 0 1 0
	1 0 1 0 1


*/

import java.util.Scanner;
class  ChessBoardPattern
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's ");
		int col = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=col;j++)
			{
				if ((i+j)%2==0)
				{
					System.out.print("1" + " ");
				}
				else
				{
					System.out.print("0" + " ");
				}
			}
			System.out.println();
		}
	}
}