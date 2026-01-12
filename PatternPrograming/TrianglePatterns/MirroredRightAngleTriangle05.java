/*
 
				a
			  b b
			c c c
		  d d d d
		e e e e e

*/

import java.util.Scanner;
class MirroredRightAngleTriangle05
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		char ch = 'a';
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=row;j++)
			{
                if (i+j>=row+1)
                {
					System.out.print( ch + " ");
                }
				else
				{
                    System.out.print(" " + " ");
			    }
		}
		ch++;
		System.out.println();
	}
}
}