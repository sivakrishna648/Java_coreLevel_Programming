import java.util.Scanner;
public class SumOfDigitsAndFactors {
	public static int sumOfDigits(int num)
	{
		int sum = 0;
		while(num > 0)
		{
			int ld = num % 10;
			sum = sum+ld;
			num = num / 10;
		}
		return sum;
	}
	public static void printFactors(int num)
	{
		for(int i = 1; i <= num; i++)
		{
			if(num % i == 0)
				System.out.print(i + " ");
		}
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any number: ");
		int num = sc.nextInt();
		int sum = sumOfDigits(num);
		System.out.println("The sum of digits is: " + sum);
		System.out.print("The factors of " + sum + " are: ");
		printFactors(sum);
	}
}