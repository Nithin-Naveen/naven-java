import java.util.Scanner;

public class java {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your name: ");
            String input = scanner.nextLine().trim();
            
            if (input.equalsIgnoreCase("naveen")) {
                System.out.println("love you mithuna");
            } else {
                System.out.println("Hello, " + input + "!");
            }
        }
    }
}