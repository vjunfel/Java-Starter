import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double num1;
        double num2;
        char operator;
        double result;

        System.out.print("Enter first number: ");
        num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        num2 = scanner.nextDouble();

        System.out.print("Enter operator (+, -, *, /) ");
        operator = scanner.next().charAt(0);

        switch (operator) {
            case '+' -> {
                result = num1 + num2;
                System.out.printf("The result of %.1f %c %.1f = %.1f",
                        num1, operator, num2, result);
            }
            case '-' -> {
                result = num1 - num2;
                System.out.printf("The result of %.1f %c %.1f = %.1f",
                        num1, operator, num2, result);
            }
            case '*' -> {
                result = num1 * num2;
                System.out.printf("The result of %.1f %c %.1f = %.1f",
                        num1, operator, num2, result);
            }
            case '/' -> {
                result = num1 / num2;
                System.out.printf("The result of %.1f %c %.1f = %.1f",
                        num1, operator, num2, result);
            }
            default -> System.out.println("Invalid input");
        }

        scanner.close();
    }
}