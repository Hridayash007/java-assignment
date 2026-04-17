import java.util.Scanner;
public class SumProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter the second number: ");
        double num2 = sc.nextDouble();
        sc.close();

        double sum = num1 + num2;
        double product = num1 * num2;

        System.out.println("The sum of the two numbers is: " + sum);
        System.out.println("The product of the two numbers is: " + product);
    }
    
}
