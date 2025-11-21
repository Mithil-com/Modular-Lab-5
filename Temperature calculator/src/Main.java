import java.util.Scanner;

public class Main {

    public static void displayMenu() {

        System.out.println("1. Add 2 numbers");
        System.out.println("2. Divide 2 numbers");
        System.out.println("3. Multiply 2 numbers");
        System.out.println("4. Subtract 2 numbers");

    }

    public static void add(int a, int b) {
        System.out.println(a + b);

    }

    public static void divide(int a, int b) {
        System.out.println(a / b);
    }
    public static void multiply(int a, int b) {
        System.out.println(a * b);
    }
    public static void subtract(int a, int b) {
        System.out.println(a - b);
    }
    public static void main(String [] args) {

        displayMenu();
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        if (c == 1) {
            add(a, b);
        }
        else if (c == 2) {
            divide(a, b);
        }
        else if (c == 3) {
            multiply(a, b);
        }
        else if (c == 4) {
            subtract(a,b);

        }

    }
}