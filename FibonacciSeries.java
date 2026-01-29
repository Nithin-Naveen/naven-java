import java.util.Scanner; 
public class FibonacciSeries { 
// Recursive method to find nth Fibonacci number 
public static int fibonacciRecursive(int n) { 
if (n <= 1) { 
return n; 
} 
return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2); 
} 
// Non-recursive method to print Fibonacci series 
public static void fibonacciNonRecursive(int terms) { 
int first = 0, second = 1; 
System.out.print(first + " " + second); 
for (int i = 2; i < terms; i++) { 
int next = first + second; 
System.out.print(" " + next); 
first = second; 
second = next;
} 
System.out.println(); 
} 
public static void main(String[] args) { 
    try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter the number of terms: ");
        int terms = scanner.nextInt();
// Non-recursive approach
fibonacciNonRecursive(terms);
System.out.print("Enter the position (n) to find nth Fibonacci number: ");
int n = scanner.nextInt();
// Recursive approach
System.out.println("The " + n + "th Fibonacci number is: " + fibonacciRecursive(n));
    } 
} 
}