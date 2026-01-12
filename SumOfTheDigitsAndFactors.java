import java.util.Scanner;
public class SumOfDigitsAndFactors {
	public static int sumOfDigits(int num)
	{
		int sum = 0;
		while(num > 0)
		{
			int digit = num % 10;
			sum += digit;
			num = num / 10;
		}
		return sum;
	}
	public static void printFactors(int num)
	{
		System.out.print("The factors of " + num + " are: ");
		for(int i = 1; i <= num; i++)
		{
			if(num % i == 0)
				System.out.print(i + " ");
		}
		System.out.println();
	}
	public static void main(String[] args)
	{
		int num = 1234;
		System.out.println("Input: " + num);
		int sum = sumOfDigits(num);
		System.out.println("The sum of digits is: " + sum);
		printFactors(sum);
	}
}
