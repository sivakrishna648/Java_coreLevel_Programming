import java.util.Scanner;
class oddexpo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number...");
		int num = sc.nextInt();
		int temp = num;
		int count = 0;
		int sum = 0;
		while (num>0)
		{
			num = num/10;
			count++;
		}
		System.out.println(count);
        while (temp>0)
        {
			int ld = temp%10;
            int expo = 1;
			int countf = 0;
				for (int i = 1;i<=count;i++)
				{
                  if (ld%i==0)
                  {
					countf++;  
                  }
				  if(countf==2)
					{
					  expo = expo * ld;
				  }
				}
				sum = sum + expo;
			temp = temp/10;
        }
        System.out.println(sum);
	}
}
