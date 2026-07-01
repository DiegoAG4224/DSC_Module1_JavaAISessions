
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter client name:");
        String name = scanner.nextLine();
        System.out.println("Enter the total of people in the table: ");
        int people = scanner.nextInt();

        System.out.println("Table reserved for " + name + " with " + people + " people.");

        double subtotal = 200;
        boolean discountApplied = true;
        boolean totalDiscountApplied = subtotal > 100 && discountApplied;
        System.out.println("applied discount? " + totalDiscountApplied);
    }
}
