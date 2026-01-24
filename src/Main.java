import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        /* ENHANCED SWITCH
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
        */

        /*
        // NESTED LOOPS

        int column;
        int row;
        char symbol;

        System.out.println("Enter the number of columns: ");
        column = scanner.nextInt();

        System.out.println("Enter the number of rows: ");
        row = scanner.nextInt();

        System.out.println("Enter the symbol: ");
        symbol = scanner.next().charAt(0);

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print(symbol + " ");
            }
            System.out.println();
        }

         */

        // OVERLOADED METHODS
        String ordinary = makePizza();
        String pepperoni = makePizza("Pepperoni");
        String cheese = makePizza("Cheese", "Pepperoni");

        System.out.println(ordinary);
        System.out.println(pepperoni);
        System.out.println(cheese);
    }

    static String makePizza() {
        return "You have made an ordinary pizza!";
    }
    static String makePizza(String name) {
        return "You have made a " + name + " pizza!";
    }
    static String makePizza(String toppings, String name) {
        return "You have made a " + toppings + " " + name + " pizza!";
    }

}