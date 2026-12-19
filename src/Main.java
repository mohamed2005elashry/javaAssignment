import java.util.Arrays;
import java.util.Scanner;


public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("_________________________");
            System.out.println("Number Analyzer Menu");
            System.out.println("_________________________");
            System.out.println("1 -> Print Numbers 10 to 1");
            System.out.println("2 -> Print Even/Odd Report");
            System.out.println("3 -> Check Number Type");
            System.out.println("4 -> Calculate Sum Between Two Numbers");
            System.out.println("5 -> Exit");
            System.out.println("_________________________");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    printNumbersDescending();
                    break;
                case 2:
                    printEvenOrOdd();
                    break;
                case 3:
                    System.out.println("Enter the number");
                    int number = scanner.nextInt();
                    String checkNumber = checkNumberType(number);
                    System.out.println(checkNumber);
                    break;
                case 4:
                    System.out.println("Enter the first number1");
                    int number1 = scanner.nextInt();
                    System.out.println("Enter the second number2");
                    int number2 = scanner.nextInt();
                    int sum = calculateSum(number1, number2);
                    System.out.println("The total is : " + sum);
                    break;
                case 5:
                    System.out.println("Thank you for using Number Analyzer.");
                    break;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        } while (choice != 5);

        scanner.close();
    }
    public static void printNumbersDescending(){
        for(int i = 10; i > 0; i--){
            System.out.println(i);

        }
    }
    public static void printEvenOrOdd(){
        for(int j = 1; j <= 10; j++){
            if (j % 2 == 0) {
                System.out.println(j + " -> Even");
            } else {
                System.out.println(j + " -> Odd");
            }
        }
    }
//     @param number the integer value to inspect
//     @return a text label indicating the sign of the number
    public static String checkNumberType(int number){
        if(number > 0){
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        }else {
            return "Zero";
        }
    }
//    @param number1 the first operand in the addition
//    @param number2 the second operand in the addition
//    @return the sum of number1 and number2
    public static int calculateSum(int number1, int number2){
        return (number1 + number2);
    }
}