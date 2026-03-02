import java.util.Scanner;

// Class to calculate area of triangle in sq cm and sq inch
public class TriangleArea {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter base in cm: ");
        double base = input.nextDouble();

        System.out.print("Enter height in cm: ");
        double height = input.nextDouble();

        double areaInSquareCm = 0.5 * base * height;

        double cmPerInch = 2.54;
        double areaInSquareInch = areaInSquareCm / (cmPerInch * cmPerInch);

        System.out.println("Area in square cm: " + areaInSquareCm);
        System.out.println("Area in square inch: " + areaInSquareInch);

        input.close();
    }
}