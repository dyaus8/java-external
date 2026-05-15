import java.util.Scanner;

public class q1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, sum;

        System.out.println("Enter 1st Number: ");
        a = sc.nextInt();

        System.out.println("Enter 2nd Number: ");
        b = sc.nextInt();

        sum = a+b;

        System.out.println("Sum: " + sum);
        sc.close();
    }
}