import java.util.Scanner;
class UsingMethods_Sumof_extreme_and_mean_digits 
{
	
	public static void meanDigit(int num)
	{
		 int sumextreme = 0;
	     int lastDig = num%10;
	     num = num/10;
		int summean = 0;
		while (num>9)
		{
			int ld = num%10;
			summean = summean + ld;
			num = num/10;
		}
         System.out.println(summean);
		 sumextreme = lastDig + num;
		 System.out.println(sumextreme);
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt(); 
		meanDigit(num);

	}
}

