
import java.util.Scanner;
class sumofExponential_of_digit 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		System.out.println("Enter n number..");
		int n = sc.nextInt();
		int sum = 0;

		while (num>0)
		{
			int expo = 1;
			int ld = num%10;

			for (int i = 1;i<=n;i++)
		{
			expo = expo*ld;
		} 
           sum = sum+expo;
		    num=num/10;
		}
	
        System.out.println("sum of Exponential value:- "+sum);

	}
}
