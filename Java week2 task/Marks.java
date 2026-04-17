import java.util.Scanner;   
public class Marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the marks obtained in 1st subject: ");
        double marks1 = sc.nextDouble();
        System.out.print("Enter the marks obtained in 2nd subject: ");
        double marks2 = sc.nextDouble();
        System.out.print("Enter the marks obtained in 3rd subject: ");
        double marks3 = sc.nextDouble();
        System.out.print("Enter the marks obtained in 4th subject: ");
        double marks4 = sc.nextDouble();
        sc.close();
        Double totalMarks = marks1 + marks2 + marks3 + marks4;
        Double percentage = (totalMarks / 400) * 100;
        System.out.print("The division is: ");
        if (percentage >= 70){
            System.out.println("First Class");
        }
        else if (percentage >59){
            System.out.println("Second Upper Class");
        }
        else if (percentage >49){
            System.out.println("Second Class");
        }
        else if (percentage >39){
            System.out.println("Third Class");
        }
        else{
            System.out.println("Fail");
        }       
}
}
