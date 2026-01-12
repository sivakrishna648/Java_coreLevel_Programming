/*
			e d c b a
			  e d c b
				e d c
				  e d
					e
*/

import java.util.Scanner;
class ReverseMirroredRightAngleTriangle04 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the no.of rows..");
		int row = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			char ch = (char)(96 + row);
			for (int j = 1;j<=row;j++)
			{
				if (i<=j)
				{
					System.out.print( ch + " ");
					ch--;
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
