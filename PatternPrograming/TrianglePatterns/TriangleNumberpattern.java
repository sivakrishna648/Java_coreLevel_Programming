/*
		1
		2 2
		3 3 3
		4 4 4 4
		5 5 5 5 5
		6 6 6 6 6 6
		7 7 7 7 7 7 7

*/

import java.util.Scanner;
class TriangleNumberpattern 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=i;j++)
			{
				System.out.print(i + " ");
				
			}
			System.out.println();
		}
	}
}
