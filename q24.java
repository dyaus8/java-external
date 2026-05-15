import java.util.Scanner;

public class q24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r, c;

        System.out.println("Enter Number of Rows of Matrix: ");
        r = sc.nextInt();
        System.out.println("Enter Number of Columns of Matrix: ");
        c = sc.nextInt();

        int[][] matrix1 = new int[r][c];
        int[][] matrix2 = new int[r][c];

        System.out.println("Enter 1st Matrix: ");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                matrix1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter 2nd Matrix: ");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                matrix2[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matrix 1: ");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                System.out.print(matrix1[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Matrix 2: ");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                System.out.print(matrix2[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Addition: ");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                System.out.print(matrix1[i][j]+matrix2[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
