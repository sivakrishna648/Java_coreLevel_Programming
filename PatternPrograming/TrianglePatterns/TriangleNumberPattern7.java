/*
			1
			a b
			1 2 3
			a b c d
			1 2 3 4 5
*/

import java.util.Scanner;
class TriangleNumberPattern7 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
			char ch = 'a';
			int num = 1;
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