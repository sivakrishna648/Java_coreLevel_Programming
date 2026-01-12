import java.util.Scanner;
class Armstrong 
{
	public static int count (int num)
	{
		int count = 0;
		while (num>0)
		{
			num = num/10;
			count++;
		}
		return count;
	}
	public static int sumofexpo(int num,int count)
	{
		int sum = 0;
		while (num>0)
		{
			int expo = 1;
			int ld = num%10;
			for (int i = 1;i<=count;i++)
			{
				expo = expo * ld;
			}
			num = num/10;
			sum = sum + expo;
		}
		return sum;
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int temp = num;
		int count = count(num);
		 int sum = sumofexpo(num,count);
		 System.out.println(sum);
		 if (temp == sum)
		 {
			 System.out.println(temp+" is a arm Strong");
		 }
		 else
		{
             System.out.println(temp+" is not a arm Strong");
		 }
	}
}
