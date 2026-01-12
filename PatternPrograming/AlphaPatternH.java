/*

			*           *
			*           *
			*           *
			* * * * * * *
			*           *
			*           *
			*           *
*/

import java.util.Scanner;
class AlphaPatternH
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
				if (j==1 || j==col || i==row/2+1)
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