import java.util.Scanner;
class Shiva 
{
	public static void Spattern(int i,int row,int col)
	{
       for (int j = 1;j<=col;j++)
       {
          if ((i==1 && j!=1) || (j==1 && i<row/2+1 && i!=1) || (j==col && i>row/2+1 && i!=row ) || (i==row && j!=col) || (i==row/2+1 && j!=1 && j!=col))

			System.out.print("* ");
			else
			System.out.print("  ");
       }
	}
    public static void Hpattern(int i,int row,int col)
	{
		for (int j = 1;j<=col;j++)
		{
			if (j==1 || j==col || i==row/2+1)
			System.out.print("* ");
			else
			System.out.print("  ");
		}
	}
	public static void Ipattern(int i,int row,int col)
	{
		for (int j = 1;j<=col;j++)
		{
			if (i==1 || i==row || j==col/2+1)
			System.out.print("* ");
			else
			System.out.print("  ");
		}
	}
	public static void Vpattern(int i,int row,int col)
	{
		for (int j = 1;j<=col;j++)
		{
			if ((i==j && i<=row/2+1) || (i+j==row+1 && i<=row/2+1))
			System.out.print("* ");
			else
			System.out.print("  ");
		}
	}
	public static void Apattern(int i,int row,int col)
	{
		for (int j = 1;j<=col;j++)
		{
			if ((i==1 && j!=1 && j!=col) || (j==1 && i!=1) || (j==col && i!=1) || (i==row/2+1))
			System.out.print("* ");
			else
			System.out.print("  ");
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of row's ");
		int row = sc.nextInt();
		System.out.println("Enter the no.of col's ");
		int col = sc.nextInt();
		for (int i = 1;i<=row;i++)
		{
            Spattern(i,row,col);
			System.out.print("  ");

			Hpattern(i,row,col);
			System.out.print("  ");

			Ipattern(i,row,col);
			System.out.print("  ");

			Vpattern(i,row,col);
			System.out.print("  ");

			Apattern(i,row,col);
			System.out.print("  ");

			System.out.println();

		}
	}
}
