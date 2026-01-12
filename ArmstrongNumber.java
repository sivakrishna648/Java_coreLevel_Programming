import java.util.Scanner;
class ArmstrongNumber 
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
		public static int exponential(int temp,int count)
	{
			int sum = 0;
			while (temp>0)
			{
				int exp = 1;
				int ld = temp%10;
				for (int i = 1;i<=count;i++)
			{
               exp = exp * ld;
			}
             sum = sum + exp;
			 temp = temp/10;
			}
			return sum;
    
		}
      public static void main(String[] args)
	{
		  Scanner sc = new Scanner(System.in);
		  System.out.println("Enter any number..");
		  int num = sc.nextInt();
		  int temp = num;
		  int temp2 = num;
		  int count = count(num);
		  System.out.println("count of digits"+count);
            int sumofexp = exponential(temp,count);
			System.out.println("sum of exp"+sumofexp);

			if (temp2 == sumofexp)
			{
               System.out.println("is a armstrong number..");
			}
			else
		{
				System.out.println("is not a armstrong number..");
			}                                                                      

	  }
	}
  

