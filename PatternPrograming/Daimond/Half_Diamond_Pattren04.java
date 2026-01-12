/*
      a
    1 1
  b b b
2 2 2 2
  b b b
    1 1
      a

*/

import java.util.Scanner;
class Half_Diamond_Pattren04
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();

		int star = 1;
		int space = row/2;
		char ch = 'a';
		int num = 1;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
				System.out.print(" " + " ");
			}
			for (int k = 1;k<=star;k++)
			{
				if (i%2==0)
				{
					System.out.print(num + " ");
					
				}
				else
				{
					System.out.print(ch + " ");
				}
			}
			if (i<=row/2)
			{
				star++;
				space--;
			if (i%2==0)
			{
				num++;	
			}
			else
			{
               ch++; 
			}
			}
			else
			{
				star--;
				space++;

				if (i%2==0)
			{
				ch--;	
			}
			else
			{
               num--; 
			}
			}
			
			System.out.println();
		}
	}
}
