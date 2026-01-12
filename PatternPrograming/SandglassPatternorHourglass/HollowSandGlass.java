/*
			* * * * * * *
			  *       *
				*   *
				  *
				*   *
			  *       *
			* * * * * * *

*/


import java.util.Scanner;
class HollowSandGlass 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=row;j++)
			{
				if (i==1 || i==row || i+j == row+1 || i==j)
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
