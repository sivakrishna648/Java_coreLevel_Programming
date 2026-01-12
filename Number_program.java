import java.util.Scanner;
class Number_program {
	public static int count(int num)
	{
		int count = 0;
		while (num>0)
		{
			int ld = num%10;
			count++;
			num = num/10;
		}
		return count;
	}
	public static void exponential(int temp,int count)
	{
		while (temp>0)
		{
			int expo = 1;
			int last = temp%10;
			for (int i = 1;i<=count;i++)
			{
				expo = expo * last;
			}
			System.out.println(expo);
			temp = temp/10;
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num number..");
		int num = sc.nextInt();
		int temp = num;
		
	    int count = count(num);
		System.out.println(count);
		exponential(num,count);	
	}
}
