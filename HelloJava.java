import java.util.Scanner;

public class HelloJava {
    public static void main(String[] args) {
        // 1. Print output to the console
        System.out.println("Hello, Java!");

        // 2. Variables and basic arithmetic
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println("Sum: " + sum);

        // 3. Read user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        // 4. Conditional check
        if (!name.isBlank()) {
            System.out.println("Welcome, " + name + "!");
        } else {
            System.out.println("Welcome, guest!");
        }

        scanner.close();
    }
}
