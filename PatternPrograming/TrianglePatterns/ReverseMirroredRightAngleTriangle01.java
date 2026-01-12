/*
			5 5 5 5 5
			  4 4 4 4
				3 3 3
				  2 2
					1

*/

import java.util.Scanner;
class ReverseMirroredRightAngleTriangle01 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the no.of rows..");
		int row = sc.nextInt();
		int num = row;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=row;j++)
			{
				if (i<=j)
				{
					System.out.print( num + " ");
				}
				else
				{
					System.out.print(" " + " ");
				}
			}
			num--;
			System.out.println();
		}
	}
}
