import java.util.Scanner;

public class factorial {
    
    // Method to calculate factorial of a number
    public static long calculateFactorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Factorial Series Calculator ===");
        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();
        
        System.out.println("\nFactorial Series:");
        System.out.println("----------------");
        
        for (int i = 1; i <= n; i++) {
            long factorial = calculateFactorial(i);
            System.out.println(i + "! = " + factorial);
        }
        
        sc.close();
    }
}
