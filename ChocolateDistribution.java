import java.util.Scanner;

// Class to divide chocolates among children
public class ChocolateDistribution {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        int numberOfChildren = input.nextInt();

        int chocolatesPerChild = numberOfChocolates / numberOfChildren;
        int remainingChocolates = numberOfChocolates % numberOfChildren;

        System.out.println("Each child gets " + chocolatesPerChild +
                " chocolates and remaining chocolates are " + remainingChocolates);

        input.close();
    }
}