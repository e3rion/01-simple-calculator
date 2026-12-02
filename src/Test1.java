import java.util.Scanner;

public class Test1 {

    public static void main(String[] args) {

        int number1;
        int number2;
        char operator;
        int result;

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("Enter the first number: ");
            if (!scanner.hasNextInt()) {
                String input = scanner.next();

                if (input.equalsIgnoreCase("q")) {
                    break;
                }

                System.out.println("Invalid input, enter a number or 'q' to quit.");
                continue;
            }
            number1 = scanner.nextInt();
            System.out.println("Enter the second number: ");
            if (!scanner.hasNextInt()) {
                String input = scanner.next();

                if (input.equalsIgnoreCase("q")) {
                    break;
                }

                System.out.println("Invalid input, enter a number or 'q' to quit.");
                continue;
            }
            number2 = scanner.nextInt();


            do {

                System.out.println("Choose an operator(+, -, *, /, %): ");
                operator = scanner.next().charAt(0);


                if (operator != '+' && operator != '-' && operator != '*' && operator != '/' && operator != '%') {
                    System.out.println("Invalid operator, try again.");
                }
            } while (operator != '+' && operator != '-' && operator != '*' && operator != '/' && operator != '%');

            if (operator == '+') {
                result = number1 + number2;
                System.out.println(result);
            } else if (operator == '-') {
                result = number1 - number2;
                System.out.println(result);
            } else if (operator == '*') {
                result = number1 * number2;
                System.out.println(result);
            } else if (operator == '/') {
                if (number2 == 0) {
                    System.out.println("Error: Can't devide by 0 !");
                } else {
                    result = number1 / number2;
                    System.out.println(result);
                }
            } else if (operator == '%') {
                if (number2 == 0) {
                    System.out.println("Error: Can't modulo by 0 !");
                } else {
                    result = number1 % number2;
                    System.out.println(result);
                }
            }



        }

        scanner.close();




    }






}
