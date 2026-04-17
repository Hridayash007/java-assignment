import java.util.Scanner;

public class Combined {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Square
        System.out.print("Enter side of square: ");
        double side = sc.nextDouble();
        double areaSquare = side * side;
        double perimeterSquare = 4 * side;

        // Simple Interest
        System.out.print("Enter Principal (P): ");
        double p = sc.nextDouble();
        System.out.print("Enter Rate (R): ");
        double r = sc.nextDouble();
        System.out.print("Enter Time (T): ");
        double t = sc.nextDouble();
        double si = (p * r * t) / 100;

        // Triangle
        System.out.print("Enter base of triangle: ");
        double base = sc.nextDouble();
        System.out.print("Enter height of triangle: ");
        double height = sc.nextDouble();
        double triangleArea = 0.5 * base * height;

        // Cube
        System.out.print("Enter side of cube: ");
        double cubeSide = sc.nextDouble();
        double cubeVolume = cubeSide * cubeSide * cubeSide;

        // Cuboid
        System.out.print("Enter length of cuboid: ");
        double length = sc.nextDouble();
        System.out.print("Enter breadth of cuboid: ");
        double breadth = sc.nextDouble();
        System.out.print("Enter height of cuboid: ");
        double cuboidHeight = sc.nextDouble();
        double cuboidVolume = length * breadth * cuboidHeight;

        // Output
        System.out.println("\n--- Results ---");
        System.out.println("Area of Square = " + areaSquare);
        System.out.println("Perimeter of Square = " + perimeterSquare);
        System.out.println("Simple Interest = " + si);
        System.out.println("Area of Triangle = " + triangleArea);
        System.out.println("Volume of Cube = " + cubeVolume);
        System.out.println("Volume of Cuboid = " + cuboidVolume);

        sc.close();
    }
}
