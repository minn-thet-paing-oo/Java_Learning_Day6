import java.util.Scanner;

public class ScannerEg {
    public static void main(String[] args) {
        System.out.println("Enter a number: ");
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        System.out.println("You entered: " + number);
        scanner.close();
    }
}
