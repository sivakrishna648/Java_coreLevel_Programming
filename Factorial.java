import java.util.Scanner;
class Factorial 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your number: ");
		int s = sc.nextInt();
		int fact = 1;
		for (int i = 1;i<=s;i++)
		{
			fact = fact*i;
		}
		System.out.println("Factorial of the given number"+s+"="+fact);
	}
}
