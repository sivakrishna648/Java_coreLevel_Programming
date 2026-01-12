import java.util.Scanner;
public class SumOfEvenDigitsAndFactorial {
	public static int sumOfEvenDigits(int num)
	{
		int sum = 0;
		while(num > 0)
		{
			int ld = num % 10;
			if(ld % 2 == 0)
				sum = sum + ld;
			num = num / 10;
		}
		return sum;
	}
	public static int factorial(int num)
	{
		int fact = 1;
		for(int i = 1; i <= num; i++)
		{
			fact = fact * i;
		}
		return fact;
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any number: ");
		int num = sc.nextInt();
		
		int sum = sumOfEvenDigits(num);
		System.out.println("The sum of even digits is: " + sum);
		int fact = factorial(sum);
		System.out.println("The factorial of " + sum + " is: " + fact);
	}
}