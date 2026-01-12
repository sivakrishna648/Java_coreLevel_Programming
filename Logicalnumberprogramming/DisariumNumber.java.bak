import java.util.Scanner;
class DisariumNumber 
{
	public static int count(int num)
	{
		int count = 0;
		while (num>0)
		{
			num = num/10;
			count++;
		}
		return count;
	}
	public static int sumofExpo(int num, int count)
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
			sum = sum + expo;
			count--;
			num = num/10;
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
		System.out.println(count);
		int sum = sumofExpo(num,count);
		System.out.println(sum);
		if (sum == temp)
		{
            System.out.println(sum+ " is a dasieram number");
		}
	}
}
