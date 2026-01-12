/*
		1
		2 3
		4 5 6         <= Floyd's right angle Triangle
		7 8 9 10
*/

import java.util.Scanner;
class TriangleNumberPattern5 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int num = 1;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=i;j++)
			{
              System.out.print(num + " ");
			  num++;
			}
			System.out.println();
		}
	}
}
