/*
	1 a 2 a
	3 b 4 b
	5 c 6 c
	7 d 8 d
*/
import java.util.Scanner;
class NumberPattern20 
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
				   System.out.print(ch + " ");
			   }
			   else
			   {
                  System.out.print(num + " ");
				  num++;
			   }
           }
		   ch++;
		   System.out.println();
		}
	}
}
//row out side the innerloop
//col in side the innerloop
