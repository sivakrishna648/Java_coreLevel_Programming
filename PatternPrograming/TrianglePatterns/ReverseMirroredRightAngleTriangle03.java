/*
			e e e e e
			  d d d d
				c c c
				  b b
					a
*/

import java.util.Scanner;
class ReverseMirroredRightAngleTriangle03
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the no.of rows..");
		int row = sc.nextInt();
		char ch = (char)(96 + row);
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=row;j++)
			{
				if (i<=j)
				{
					System.out.print( ch + " ");
				}
				else
				{
					System.out.print(" " + " ");
				}
			}
			ch--;
			System.out.println();
		}
	}
}
