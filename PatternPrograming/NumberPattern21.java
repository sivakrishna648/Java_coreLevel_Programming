/*
	a 1 b 1
	c 2 d 2
	e 3 f 3
	g 4 h 4
*/
import java.util.Scanner;
class NumberPattern21 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's ");
		int col = sc.nextInt();
		char ch = 'a';
		int num = 1;
		for (int i = 1;i<=row;i++)
		{
           for (int j = 1;j<=col;j++)
           {
			   if (j%2==0)
			   {
				   System.out.print(num + " ");
			   }
			   else
			   {
                  System.out.print(ch + " ");
				  ch++;
			   }
           }
		   num++;
		   System.out.println();
		}
	}
}

