import java.util.Scanner;
public class NameInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your Interest: ");
        String interest = sc.nextLine();
        sc.close();
        System.out.println(" Hey, my name is " + name + " and my roll number is " + age + ". My field of interest are " + interest + ".");
    }
}
