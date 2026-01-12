/*
			5 4 3 2 1
			  5 4 3 2
				5 4 3
				  5 4
					5

*/

import java.util.Scanner;
class ReverseMirroredRightAngleTriangle02 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the no.of rows..");
		int row = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			int num = row;
			for (int j = 1;j<=row;j++)
			{
				if (i<=j)
				{
					System.out.print( num + " ");
					num--;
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
