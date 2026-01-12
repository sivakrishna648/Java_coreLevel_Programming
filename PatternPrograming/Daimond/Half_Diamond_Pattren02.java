/*
      1
    2 2
  3 3 3
4 4 4 4
  3 3 3
    2 2
      1
*/

import java.util.Scanner;
class Half_Diamond_Pattren02 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();

		int star = 1;
		int space = row/2;
		int num = 1;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
				System.out.print(" " + " ");
			}
			for (int k = 1;k<=star;k++)
			{
				System.out.print( num + " ");
			}
			if (i<=row/2)
			{
				star++;
				space--;
				num++;
			}
			else
			{
				star--;
				space++;
				num--;
			}
			System.out.println();
		}
	}
}
