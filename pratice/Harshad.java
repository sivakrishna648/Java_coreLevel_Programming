
import java.util.Scanner;
class Harshad 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int num = sc.nextInt();
		int temp = num;
		int sum = 0;
		while (num>0)
		{
			int ld = num%10;
            sum = sum + ld;
			num = num/10;
		}
            System.out.println(sum);
		if (temp%sum == 0)
		{
			System.out.println(temp+" is a Harshad number..");
		}
		else
		{
            System.out.println(temp+" is not a Harshad number..");
		}
	}
}
