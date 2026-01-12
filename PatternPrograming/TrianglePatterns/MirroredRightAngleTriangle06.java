/*
				e
			  d d
			c c c
		  b b b b
		a a a a a

*/

import java.util.Scanner;
class MirroredRightAngleTriangle06
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		char ch = (char)(96 + row);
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
		ch--;
		System.out.println();
	}
}
}