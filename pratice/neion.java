import java.util.Scanner;
class neion  
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int sqrt = num * num;
		int sum = 0;
		while (sqrt>0)
		{
			int ld = sqrt%10;
			sum = sum + ld;
			sqrt = sqrt/10;
		}
		if (num == sum)
		{
             System.out.println(num+" is a neion number..");
		}
		else
		{
			System.out.println(num+" is not a neion number..");
		}
	}
}
