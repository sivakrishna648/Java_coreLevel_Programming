import java.util.Scanner;
class PerfectSquare 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value..");
		int num = sc.nextInt();
        
		for (int i = 1;i<=num;i++)
		{
           int psqt = i * i;
		   System.out.println(psqt);
		}
	}
}
