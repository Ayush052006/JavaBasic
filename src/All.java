import java.util.InputMismatchException;
import java.util.Scanner;

public class All {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("hello");
        System.out.println("Press 0 to exit :");
        System.out.println("Press 1 to find no is odd or even and solve the arithmetic operation :");
        System.out.println("Press 2 to find the grade :");
        System.out.println("Press 3 to solve the table :");
        System.out.println("Press 4 to find year is leap or not :");
        System.out.println("Press 5 to find number is prime or not :");

        while (true) {
            System.out.println("Enter option number :");
            int no = -1;
            try {
                no = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next(); // clear invalid input
                continue;
            }

            if (no == 0) {
                System.out.println("thank you !!!");
                break;
            } else if (no == 1) {
                try {
                    System.out.println("Enter num1 :");
                    int num1 = scanner.nextInt();
                    System.out.println(num1 % 2 == 0 ? "Number is even" : "Number is odd");

                    System.out.println("Enter num2 :");
                    int num2 = scanner.nextInt();
                    System.out.println(num2 % 2 == 0 ? "Number is even" : "Number is odd");

                    System.out.println("addition       :" + (num1 + num2));
                    System.out.println("subtraction    :" + (num1 - num2));
                    System.out.println("multiplication :" + (num1 * num2));

                    try {
                        System.out.println("divide         :" + (num1 / num2));
                    } catch (ArithmeticException e) {
                        System.out.println("Arithmetic exception: Division by zero is not allowed.");
                    }

                    try {
                        System.out.println("modulus        :" + (num1 % num2));
                    } catch (ArithmeticException e) {
                        System.out.println("Arithmetic exception: Modulus by zero is not allowed.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter integer numbers.");
                    scanner.next(); // clear invalid input
                }
            } else if (no == 2) {
                try {
                    System.out.println("GRADE");
                    System.out.println("Enter number of marks:");
                    int marks = scanner.nextInt();

                    if (marks <= 100 && marks >= 85) {
                        System.out.println("Grade A");
                    } else if (marks <= 84 && marks >= 70) {
                        System.out.println("Grade B");
                    } else if (marks <= 69 && marks >= 55) {
                        System.out.println("Grade C");
                    } else if (marks <= 54 && marks >= 40) {
                        System.out.println("Grade D");
                    } else if (marks <= 39 && marks >= 0) {
                        System.out.println("Grade F");
                    } else {
                        System.out.println("WRONG ENTRY");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter an integer.");
                    scanner.next(); // clear invalid input
                }
            } else if (no == 3) {
                try {
                    System.out.println("Enter number table:");
                    int table = scanner.nextInt();
                    for (int i = 1; i <= 10; i++) {
                        System.out.println(table + " * " + i + " = " + (table * i));
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter an integer.");
                    scanner.next(); // clear invalid input
                }
            } else if (no == 4) {
                try {
                    System.out.println("Enter the year:");
                    int year = scanner.nextInt();
                    if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                        System.out.println("Leap Year");
                    } else {
                        System.out.println("Not a Leap Year");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a valid year (integer).");
                    scanner.next(); // clear invalid input
                }
            } else if (no == 5) {
                try {
                    System.out.println("Enter number:");
                    int number = scanner.nextInt();

                    if (number == 1) {
                        System.out.println(number + " is neither PRIME nor COMPOSITE");
                    } else {
                        int noOfFactors = 0;
                        for (int i = 1; i <= number; i++) {
                            if (number % i == 0) {
                                noOfFactors++;
                            }
                        }
                        if (noOfFactors == 2) {
                            System.out.println(number + " is PRIME.");
                        } else {
                            System.out.println(number + " is NOT PRIME.");
                        }
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter an integer.");
                    scanner.next(); // clear invalid input
                }
            } else {
                System.out.println("Invalid option. Please enter a number between 0 and 5.");
            }
        }

        scanner.close();
    }
}
