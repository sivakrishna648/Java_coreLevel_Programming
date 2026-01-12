/*
				1
			  0 1 0
			1 0 1 0 1
		  0 1 0 1 0 1 0
		1 0 1 0 1 0 1 0 1
*/

import java.util.Scanner;
class PyramidPattern10
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
        int space = row-1;
		int number = 1;
		int step = 0;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
                 System.out.print(" " + " ");

			}
			for (int k = 1;k<=number;k++)
			{
				step++;
				if (step%2==0)
				{
					System.out.print( 0 + " ");
				}
				else
				{
					System.out.print(1 + " ");
				}

			}
			number = number + 2;
			space--;
			System.out.println();
		}
	}
}
