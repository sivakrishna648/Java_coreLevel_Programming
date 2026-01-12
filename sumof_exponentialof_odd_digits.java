
import java.util.Scanner;
class sumof_exponentialof_odd_digits 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number..");
		int num = sc.nextInt();
		int count = 0;
		int temp = num;
		int sum = 0;
		while (num>0)
		{
            num = num/10;
			count++;
		}
		System.out.println("the count of Digits "+count);

     while (temp>0)
     {   int expo = 1;
		 int ld = temp%10;
		 if (ld%2!=0)
		 {
		 for (int i = 1;i<=count;i++)
		 {
			 expo = expo * ld;
		 }
		 sum = sum + expo;
		 }
	 temp = temp/10;

}
System.out.println(sum);
	}
}
