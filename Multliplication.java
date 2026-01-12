import java.util.Scanner;
class Multliplication
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your num value: ");
		int num = sc.nextInt();
        System.out.print("Enter your n value: ");
		int n = sc.nextInt();

		for (int i=1;i<=n;i++)
		{
			int product = num*i;
			System.out.println(""+num+"X"+i+"= " +product);
		}
		
	}
}
