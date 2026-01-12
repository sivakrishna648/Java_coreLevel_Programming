/*
				  1
				1 0 1
			  1 0 1 0 1
			1 1 1 1 1 1 1
			  A 1 A 1 A
				A 1 A
				  A

*/


import java.util.Scanner;
class Diamond06
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		int star = 1;
		int space = row/2;
		for (int i = 1;i<=row;i++)
		{
			for (int j = 1;j<=space;j++)
			{
				System.out.print(" " + " ");
			}
			for (int k = 1;k<=star;k++)
			{
               if (i==row/2+1)
               {
				   System.out.print(1 + " ");  
               }
			   else if (i<=row/2)
			   {
				   if (k%2==0)
               {
				   System.out.print( 0 + " ");
               }
			   else
				{
				   System.out.print( 1 + " ");
			   }
			   }
			   else
				   {
				 if (k%2==0)
               {
				   System.out.print( 1 + " ");
               }
			   else
				{
				   System.out.print( "A" + " ");
			   }
			   }
			}
			if (i<=row/2)
			{
				star = star + 2;
				space--;
			}
			else
			{
				star = star - 2;
				space++;
			}
			System.out.println();
		}
	}
}
