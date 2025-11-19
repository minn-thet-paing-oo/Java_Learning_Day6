import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferReader {
    public static void main(String[] args) throws IOException {
        System.out.println("Enter a number: ");
        InputStreamReader in = new InputStreamReader(System.in); // Step 1: Create InputStreamReader for standard input
        BufferedReader bf = new BufferedReader(in); // Step 2: Wrap InputStreamReader with BufferedReader for efficient reading
        int number = Integer.parseInt(bf.readLine());
        System.out.println("You entered: " + number);
        bf.close(); // Step 3: Close the BufferedReader to free resources
    }
}