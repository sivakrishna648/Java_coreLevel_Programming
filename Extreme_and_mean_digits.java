
import java.util.Scanner;
class Extreme_and_mean_digits {
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int lastdigit = num%10;
		num = num/10;

		while (num>9)
		{
			int ld = num%10;
			System.out.println("mean digits"+ld);
			num = num/10;
		}
		System.out.println("last digit"+lastdigit);
		System.out.println("frist digit"+num);

	}
}
