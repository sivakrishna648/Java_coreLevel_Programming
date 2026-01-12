
import java.util.Scanner;
class spynummber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number...");
		int num = sc.nextInt();
		int temp = num;
		int sum = 0;
		int prod = 1;
		while (num>0)
		{
			int ld = num%10;
			sum = sum + ld;
			prod = prod * ld;
			num = num/10;
		}
		System.out.println("sum of the digits:- "+sum);
		System.out.println("product of the digits:- "+prod);
		if (sum == prod)
		{
			System.out.println(temp+" is a spy number");
		}
		else
		{
             System.out.println(temp+" is not a spy number");
		}
	}
}
