public class TryWithResources {
    public static void main(String[] args) {
        System.out.println("Enter a number: ");
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            int number = scanner.nextInt();
            System.out.println("You entered: " + number);
        } // The scanner is automatically closed here
    }
}