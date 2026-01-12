/*
		1 2 3 4 5
		1 2 3 4
		1 2 3
		1 2
		1
*/

import java.util.Scanner;
class ReverseRightAngleTriangleR2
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
                if (i+j<=row+1)
                {
					System.out.print( j + " ");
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