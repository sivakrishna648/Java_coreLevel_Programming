import java.util.Scanner;
class Sumof_extreme_and_mean_digits 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		if (num>99)
		{
		int sumextreme = 0;
		int summean = 0;
		int lastDigit = num%10;
		    num = num/10;

		while (num>9)
		{
			int ld = num%10;
			summean = summean+ld;
			num = num/10;
		}
         System.out.println("Sum of mean Digits "+summean);
		 sumextreme = lastDigit + num;
         System.out.println("Sum of Extreme Digits "+sumextreme);
		}
		else
		{
             System.out.println("cannot find the mean and extreme digits "+num+);
		}

		
	}
}
