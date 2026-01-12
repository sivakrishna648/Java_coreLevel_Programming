
import java.util.Scanner;
class SumofNthlargestandNthSmallest 
{
   public static int largest(int num,int n)
	{
       int count = 0;
	   int largest = 0;
	   for (int i = 9;i>=0;i--)
	   {
		   int temp = num;
		   while (temp>0)
		   {
			   int ld = temp%10;
			   if(ld == i)
			   {
				   count++;
				   break;
			   }
			   temp = temp/10;
		   }
		   if (count ==n)
			   {
			   largest = i;
				   break;
			   }
	   }
	   return largest;
	}
	public static int smallest(int num,int n)
	{
		int small = 0;
         int count = 0;
	   for (int i = 0;i<=9;i++)
	   {
		   int temp = num;
		   while (temp>0)
		   {
			   int ld = temp%10;
			   if(ld == i)
			   {
				   count++;
				   break;
			   }
			   temp = temp/10;
		   }
		   if (count ==n)
			   {
			   small = i;
				   break;
			   }
	   }
	   return small;
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		System.out.println("Enter n number..");
		int n = sc.nextInt();
		int sum = 0;
		int large = largest(num,n);

		if (large>0)
		{
			System.out.println(large+" is a largest number");
		}
			else{
                   System.out.println(" largest number not found ");
			}
		int small = smallest(num,n);

		if (small>0)
		{
            System.out.println(small+" is a smallest number");
		}
		else
		{
			System.out.println(" smallest number not found");
		}
		if (large>0 && small>0)
		{
			sum = large + small;
		System.out.println(sum+" sum of large and small");
		}
		if (large>0 && small>0)
		{
			if (sum%2==0)
		{
           System.out.println(sum+ " is a even number ");
		}
		else
		{
            System.out.println(sum+ " is a odd number ");
		}
		}
		else
		{
          System.out.println(" even or odd not found      b");
		}
		
	}
}
