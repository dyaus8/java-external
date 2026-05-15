import java.util.Scanner;

public class q23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r1, c1, r2, c2;

        System.out.println("Enter Rows and Columns of Matrix 1: ");
        r1 = sc.nextInt();
        c1 = sc.nextInt();
        System.out.println("Enter Rows and Columns of Matrix 2: ");
        r2 = sc.nextInt();
        c2 = sc.nextInt();

        if (r2 != c1) {
            System.out.println("Multiplication Will Not Happen: ");
            sc.close();
            return;
        }

        int[][] matrix1 = new int[r1][c1];
        int[][] matrix2 = new int[r2][c2];
        int[][] product = new int[r1][c2];

        System.out.println("Enter Matrix 1: ");
        for(int i = 0; i < r1; i++){
            for(int j = 0; j < c1; j++){
                matrix1[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter Matrix 2: ");
        for(int i = 0; i < r2; i++){
            for(int j = 0; j < c2; j++){
                matrix2[i][j] = sc.nextInt();
            }
        }
        System.out.println("Matrix 1: ");
        for(int i = 0; i < r1; i++){
            for(int j = 0; j < c1; j++){
                System.out.print(matrix1[i][j]+ " ");
            }
            System.out.println();
        }
        System.out.println("Matrix 2: ");
        for(int i = 0; i < r2; i++){
            for(int j = 0; j < c2; j++){
                System.out.print(matrix2[i][j]+ " ");
            }
            System.out.println();
        }

        // Multiplication

        for(int i = 0; i < r1; i++){
            for(int j = 0; j < c2; j++){
                product[i][j] = 0;
                for(int k = 0; k < c1; k++){
                    product[i][j] += matrix1[i][k]*matrix2[k][j];
                }
            }
        }
        System.out.println("Matrix 2: ");
        for(int i = 0; i < r1; i++){
            for(int j = 0; j < c2; j++){
                System.out.print(product[i][j]+ " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
