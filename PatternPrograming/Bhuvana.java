import java.util.Scanner;

class Bhuvana {

    public static void Bpattern(int i, int row, int col) {
        for (int j = 1; j <= col; j++) {
            if (j == 1 ||
                (i == 1 && j != col) ||
                (i == row && j != col) ||
                (i == row / 2 + 1 && j != col) ||
                (j == col && i != 1 && i != row && i != row / 2 + 1))
                System.out.print("* ");
            else
                System.out.print("  ");
        }
    }

    public static void Hpattern(int i, int row, int col) {
        for (int j = 1; j <= col; j++) {
            if (j == 1 || j == col || i == row / 2 + 1)
                System.out.print("* ");
            else
                System.out.print("  ");
        }
    }

    public static void Upattern(int i, int row, int col) {
        for (int j = 1; j <= col; j++) {
            if ((j == 1 && i != row) ||
                (j == col && i != row) ||
                (i == row && j != 1 && j != col))
                System.out.print("* ");
            else
                System.out.print("  ");
        }
    }

    public static void Vpattern(int i, int row, int col) {
        for (int j = 1; j <= col; j++) {
            if ((i == j && i <= row / 2 + 1) ||
                (i + j == row + 1 && i <= row / 2 + 1))
                System.out.print("* ");
            else
                System.out.print("  ");
        }
    }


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

    public static void Npattern(int i, int row, int col) {
        for (int j = 1; j <= col; j++) {
            if (j == 1 || j == col || i == j)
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

            Bpattern(i, row, col); 

			System.out.print("   ");

            Hpattern(i, row, col); 

			System.out.print("   ");

            Upattern(i, row, col); 

			System.out.print("   ");

            Vpattern(i, row, col); 

			System.out.print("   ");

            Apattern(i, row, col);

			System.out.print("   ");

            Npattern(i, row, col);

			System.out.print("   ");

            Apattern(i, row, col);

            System.out.println();
        }

        sc.close();
    }
}
