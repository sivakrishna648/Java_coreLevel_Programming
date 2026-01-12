
import java.util.Scanner;
class Technumberarenot 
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
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int sum = 0;
		int temp = num;
		int temp1 = num;
		int second = 0;
		int count = count(num);
		System.out.println("number of digits" +count);
		int div = 1;
			if (count%2==0)
				for (int i = 1;i<=count/2;i++)
				{
					div = div * 10;
				}
				second = temp%100;
				System.out.println("Second half "+second);
				temp = temp/100;
	            System.out.println("Frist half  "+temp);

				sum = temp + second;
				System.out.println("sum of Frist half and Second Half "+temp+"and"+second+" = "+sum);
				int sqrt = sum * sum;
                System.out.println("square of "+sum+" = "+sqrt);
				if (sqrt == temp1)
				{
                    System.out.println("is atech number");
				}
				else
			    {
					System.out.println("is not atech number");
				}


			}
		}
