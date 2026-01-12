import java.util.Scanner;
class xylemandphloem 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int temp = num;
		if (num>99)
		{
			int sumextreme = 0;
            int summean = 0;
			int ld = num%10;
			num = num/10;
				while (num>9)
				{
					int mean = num%10;
					summean = summean + mean;
					num = num/10;
				}
				sumextreme = ld + num;
				System.out.println(sumextreme);
				System.out.println(summean);


		if (sumextreme == summean)
		{
			System.out.println("is xylem");
		}
		else{
			System.out.println("is pholem");
		}
			}
		else
		{
			System.out.println("not find number");
		}
		
	}
}
