
import java.util.Scanner;
class harshadnumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int temp  = num;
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
           System.out.println(temp+" is a harshad");
		}
		else
		{
			System.out.println(temp+" is not a harshad");
		}
	}
}
