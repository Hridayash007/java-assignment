import java.util.Scanner;
public class AreaVolume {
    public static void main(String[] args) {    
        Scanner sc=new Scanner(System.in);

        // Area of triangle
        System.out.println("Enter the height of the triangle:");
        double height=sc.nextDouble();
        System.out.println("Enter the base of the triangle:");
        double base=sc.nextDouble();
        double area=0.5*base*height;
        System.out.println("The area of the triangle is: " + area);

        // Volume of cube
        System.out.print("Enter side of cube: ");
        double side = sc.nextDouble();
        double cubeVolume = side * side * side;
        System.out.println("The volume of the cube is: " + cubeVolume);

        // Volume of Cuboid
        System.out.print("Enter length of cuboid: ");
        double length = sc.nextDouble();
        System.out.print("Enter breadth of cuboid: ");
        double breadth = sc.nextDouble();
        System.out.print("Enter height of cuboid: ");
        double cuboidHeight = sc.nextDouble();
        double cuboidVolume = length * breadth * cuboidHeight;
        System.out.println("The volume of the cuboid is: " + cuboidVolume);

        sc.close();

}
}