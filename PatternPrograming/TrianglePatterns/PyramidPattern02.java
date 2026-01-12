/*
				1
			  1 2 3
			1 2 3 4 5
		  1 2 3 4 5 6 7
		1 2 3 4 5 6 7 8 9

*/

import java.util.Scanner;
class PyramidPattern02
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
        int space = row-1;
		int number = 1;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
                 System.out.print(" " + " ");

			}
			for (int k = 1;k<=number;k++)
			{
				System.out.print( k + " ");
			}
			number = number + 2;
			space--;
			System.out.println();
		}
	}
}
