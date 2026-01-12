import java.util.Scanner;
class Armstrongnumberseries 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the term value..");
		int n = sc.nextInt();
		int countArmstrong = 0;

		for (int i = 1; ;i++)
		{   
			int count = 0;
			int num = i;
			while (num>0)
			{
				num = num/10;
				count++;
			} 
			int temp = i;
			num=temp;
			 int sum = 0;
			 while (temp>0)
			 {
				 int ld = temp%10;
                  int expo = 1;

				  for (int j = 1;j<=count;j++)
			      {
				      expo = expo * ld;
			      }
			    sum = sum + expo;
				temp = temp/10;
			 }
		
		if(sum == num)
		{
			countArmstrong++;
			System.out.print(num+" ");
		}
		if(countArmstrong == n)
			break;
		}

		System.out.println();
	}
}
