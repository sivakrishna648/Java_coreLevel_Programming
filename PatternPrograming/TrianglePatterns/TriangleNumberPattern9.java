/*
			1
			a b
			2 3 4
			c d e f
			5 6 7 8 9
*/

import java.util.Scanner;
class TriangleNumberPattern9
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		char ch = 'a';
		int num = 1;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=i;j++)
			{
              if (i%2==0)
              {
				  System.out.print(ch + " ");
				  ch++;
              }
			  else
				{
				  System.out.print(num + " ");
				  num++;
			  }
			}
			 
			System.out.println();
		}
	}
}