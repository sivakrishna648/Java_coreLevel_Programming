/*

		  * * * * *
		*           *
		*           *
		*           *
		*           *
		*           *
		  * * * * *
*/

import java.util.Scanner;
class AlphaPatternO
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
				if ((i==1 && j!=1 && j!=col ) || (j==1 && i!=1 && i!=row) || (i==row && j!=1 && j!=col) || (j==col && i!=1 && i!=row) )
				{
					System.out.print("*" + " ");
				}
				else
				{
                     System.out.print(" " + " ");
				}
			}
			System.out.println();
		}
	}
}