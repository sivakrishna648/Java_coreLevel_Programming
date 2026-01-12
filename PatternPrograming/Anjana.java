import java.util.Scanner;

class Anjana {

    // A
    public static void Apattern(int i, int row, int col) {
        for (int j = 1; j <= col; j++) {
            if ((i == 1 && j != 1 && j != col) ||
                (j == 1 && i != 1) ||
                (j == col && i != 1) ||
                (i == row / 2 + 1))
                System.out.print("* ");
            else
                System.out.print("  ");
        }
    }

    // N
    public static void Npattern(int i, int row, int col) {
        for (int j = 1; j <= col; j++) {
            if (j == 1 || j == col || i == j)
                System.out.print("* ");
            else
                System.out.print("  ");
        }
    }

    // J
    public static void Jpattern(int i, int row, int col) {
        for (int j = 1; j <= col; j++) {
            if((i==1) || (j==1 && i>row/2+1 && i!=row) || (i==row && (j<=col/2+1 && j!=col/2+1 && j!=1)) || (j==col/2+1 && i!=row))
                System.out.print("* ");
            else
                System.out.print("  ");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of rows:");
        int row = sc.nextInt();

        System.out.println("Enter number of columns:");
        int col = sc.nextInt();

        for (int i = 1; i <= row; i++) {

            Apattern(i, row, col); System.out.print("   ");
            Npattern(i, row, col); System.out.print("   ");
            Jpattern(i, row, col); System.out.print("   ");
            Apattern(i, row, col); System.out.print("   ");
            Npattern(i, row, col); System.out.print("   ");
            Apattern(i, row, col);

            System.out.println();
        }

        sc.close();
    }
}
