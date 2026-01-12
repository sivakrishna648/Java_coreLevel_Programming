import java.util.Scanner;
class Countof_the_numberof_digit 
{
	public static int EvenCountDigits(int num) 
	{  int count = 0;
		while (num>0)
		{  
			int ld = num%10;
			if(ld%2==0)
			{
				count++;
			}
			num = num/10;
			System.out.println(ld);
			
		}
		return count;
	}
    public static void ExponentialDigits( int count,int temp)
		{
		   while (temp>0)
		   {
			   int expo = 1;
			   int ld = temp%10;
			   for (int i = 1;i<=count;i++)
			   {
				   expo = expo*ld;
			   }
			    temp = temp/10;
				System.out.println(ld+"power of "+count+"=" +expo);
		   }
	}
	public static void main(String[] args)
		{
		  Scanner sc = new Scanner(System.in);
		  System.out.println("Enter any number..");
		  int num = sc.nextInt();
		  int count = EvenCountDigits(num);
		  System.out.println("number of even Digits" +count);
		  int temp = num;
          ExponentialDigits(count,temp);
		  
	    }

	}
