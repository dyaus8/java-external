import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number, original, reversed = 0, remainder;

        System.out.println("Enter a Number: ");
        number = sc.nextInt();

        original = number;

        while (number != 0) {
            remainder = number % 10;
            reversed = reversed * 10 + remainder;
            number = number/10;  
        }
        if (original == reversed) {
            System.out.println("A Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
        sc.close();
    }
}
