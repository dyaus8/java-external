import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, temp;

        System.out.println("Enter 1st Number: ");
        a = sc.nextInt();

        System.out.println("Enter 2nd Number: ");
        b = sc.nextInt();

        System.out.println("Before Swap a and b = "+ a + " and " + b);

        // Swapping 
        temp = a;
        a = b;
        b = temp;

        System.out.println("After Swap a and b = "+ a + "and " + b);
        sc.close();
    }
}
