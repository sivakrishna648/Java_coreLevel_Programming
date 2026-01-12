/*
			A 1 A 1 A
			A 1 A 1
			A 1 A
			A 1
			A
*/

import java.util.Scanner;
class ReverseRightAngleTriangleR10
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
					if (j%2==0)
					{
						System.out.print(1 + " ");
					}
					else
					{
						System.out.print( "A" + " ");
					}
                }
		}
		System.out.println();
	}
}
}