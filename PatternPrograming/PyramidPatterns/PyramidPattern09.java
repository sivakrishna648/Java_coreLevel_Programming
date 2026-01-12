/*
				A
			  A 1 A
			A 1 A 1 A
		  A 1 A 1 A 1 A
		A 1 A 1 A 1 A 1 A

*/

import java.util.Scanner;
class PyramidPattern09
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
			int step = 0;
			for (int k = 1;k<=number;k++)
			{
				step++;
				if (step%2==0)
				{
					System.out.print( 1 + " ");
				}
				else
				{
					System.out.print("A" + " ");
				}

			}
			number = number + 2;
			space--;
			System.out.println();
		}
	}
}
