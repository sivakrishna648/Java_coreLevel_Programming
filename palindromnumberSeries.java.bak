import java.util.Scanner;
class PalindromNumberSeries 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the nth series number..");
        int n = sc.nextInt();
        int countPalindrom = 0;
        
        for (int i = 1; ; i++)
        {
            int num = i;
            int original = num;
            int rev = 0;
            
            while (num > 0)
            {
                int ld = num % 10;
                rev = rev * 10 + ld;
                num = num / 10;
            }
            
            if (original == rev)  
            {
                countPalindrom++;
                System.out.print(rev + " ");
                
                if (countPalindrom == n)
                    break;
            }
        }
        System.out.println();
    }
}

