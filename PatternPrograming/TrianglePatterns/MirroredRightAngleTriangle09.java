/*
				1
			  1 0
			1 0 1
		  1 0 1 0
		1 0 1 0 1

*/

import java.util.Scanner;
class MirroredRightAngleTriangle09
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			int step = 0;
			for (int j = 1;j<=row;j++)
			{
                if (i+j>=row+1)
                {
					step++;
				   if(step%2==0)
				   System.out.print(0 + " ");

				   else
                      System.out.print(1 + " ");
                }
				else

				System.out.print(" " + " ");
			
		}
		System.out.println();
	}
}
}