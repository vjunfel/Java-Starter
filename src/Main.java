import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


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

        /*
        // METHOD OVERLOADING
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

     */

        // SIMPLE BANKING PROGRAM IN JAVA
        // DECLARE VARIABLES
        double balance = 1_000;
//        double amount = 0;
        boolean isRunning = true;
        int userChoice;

        while (isRunning) {
            // DISPLAY MENU
            System.out.println("********************************");
            System.out.println("Welcome to online Banking!");
            System.out.println("********************************");
            System.out.println("press 1 - Inquire");
            System.out.println("press 2 - Deposit");
            System.out.println("press 3 - Withdraw");
            System.out.println("press 4 - Exit");
            System.out.println("********************************");

            System.out.print("Enter your choice (1-4): ");
            userChoice = scanner.nextInt();

            if (userChoice == 2 || userChoice == 3) {
                System.out.print("Enter the amount: ");
            }

            switch (userChoice) {
                case 1 -> showBalance(balance);
                case 2 -> balance = deposit(balance);
                case 3 -> balance = withdraw(balance);
                case 4 -> isRunning = exit();
                default -> System.out.println("Invalid Option");
            }
        }

        scanner.close();
    }

    static void showBalance(double balance) {
        System.out.printf("Balance: $%.2f\n", balance);
    }

    static double deposit(double balance) {
        double amount = scanner.nextDouble();

        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid amount!");
        }
        System.out.printf("Balance: $%.2f\n", balance);
        return balance;
    }

    static double withdraw(double balance) {
        double amount = scanner.nextDouble();

        if (balance >= amount) {
            System.out.println("You withdraw: " + amount);
            balance -= amount;
            System.out.printf("Balance: $%.2f\n", balance);
        }
        else if (amount < 0) {
            System.out.println("Invalid amount!");
            System.out.printf("Balance: $%.2f\n", balance);
        }
        else {
            System.out.println("Sorry, you don't have enough balance!");
            System.out.printf("Balance: $%.2f\n", balance);
        }
        return  balance;
    }

    static boolean exit() {
        System.out.println("Thank you for banking with us!");
        System.out.println("Goodbye!");
        return false;
    }
}
