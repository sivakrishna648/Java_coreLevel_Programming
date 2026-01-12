/*
		1
		a a
		2 2 2
		b b b b
		3 3 3 3 3
*/
import java.util.Scanner;
class TriangleNumberPattern8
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
              }
			  else
				{
				  System.out.print(num + " ");
			  }
			}
			  if (i%2==0)
			  {
				  ch++;
			  }
			  else
				{
				  num++;
			  }
			 
			System.out.println();
		}
	}
}