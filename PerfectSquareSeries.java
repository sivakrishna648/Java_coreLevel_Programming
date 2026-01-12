import java.util.Scanner;
class PerfectSquareSeries 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value");
		int n = sc.nextInt();
		for (int i = 1; ;i++)
		{
			int psqt = i * i;
			if (psqt == n)
			{
				System.out.println(psqt+ " is a prefectSquare");
				break;
			}
			if(psqt>n)
			{
                System.out.println(n+" is not a prefectSquare");
				break;
			}
		}
	}
}
