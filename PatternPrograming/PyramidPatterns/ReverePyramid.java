/*
		* * * * * * * * * * * * *
		  * * * * * * * * * * *
			* * * * * * * * *
			  * * * * * * *
				* * * * *
				  * * *
					*

*/

import java.util.Scanner;
class ReverePyramid
{ 
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's.. ");
		int row = sc.nextInt();
		int star = row * 2-1;
		int space = 0;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
				System.out.print(" " + " ");
			}
			for (int k = 1;k<=star;k++)
			{
                System.out.print("*" + " ");
			}
		star = star-2;
		space++;
		System.out.println();
		}
	}
}
