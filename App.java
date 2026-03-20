/*
 * Name: Dan Diep
 * Date: 3/20/2026
 * Assignment SDC230 Week 3 PA - Calculations & Unique Numbers
 *
 */
import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        //Print a header line
        System.out.println("Dan Diep - Week 3 PA Calculations & Unique Numbers");
        System.out.println("");

        //Create a Scanner object to read user input for 10 integers, then store those integers in an array.
        Scanner input = new Scanner(System.in);

        int[] userNumbers = new int[10];

        for (int i = 0; i < userNumbers.length; i++) {
            System.out.printf("Enter an integer (%d of %d): ", i + 1, userNumbers.length);
            userNumbers[i] = input.nextInt();
        }

        //Using the ArrayList "contains" method, store every unique integer from the userNumbers array into the ArrayList "uniqueNumbers".
        ArrayList<Integer> uniqueNumbers = new ArrayList<>();

        for (int number : userNumbers) {
            if (!uniqueNumbers.contains(number)) {
                uniqueNumbers.add(number);
            }
        }
        
        //Print the sum of both userNumbers and uniqueNumbers using the created calculateSum methods.
        int sumOfUserNumbers = calculateSum(userNumbers);
        int sumOfUniqueNumbers = calculateSum(uniqueNumbers);
        double avgOfUserNumbers = calculateAverage(userNumbers);
        double avgOfUniqueNumbers = calculateAverage(uniqueNumbers);

        System.out.printf("\nThe count of integers entered: %d\n", userNumbers.length);
        System.out.printf("The sum of integers entered: %d\n", sumOfUserNumbers);
        System.out.printf("The average of integers entered: %.2f\n", avgOfUserNumbers);

        System.out.printf("\nThe count of unique integers entered: %d\n", uniqueNumbers.size());
        System.out.printf("The sum of unique integers entered: %d\n", sumOfUniqueNumbers);
        System.out.printf("The average of unique integers entered: %.2f\n", avgOfUniqueNumbers);
    }

    //Create a method to calculate the sum of every number in the userNumbers array.
    public static int calculateSum(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum =+ number;
        }
        return sum;
    }
    
    //Overloaded version of the calculateSum method to calculate the sum of every unique number.
    public static int calculateSum(ArrayList<Integer> numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum =+ number;
        }
        return sum;
    }

    //Method to calculate the average of every number in the userNumbers array.
    public static double calculateAverage(int[] numbers) {
        int sum = calculateSum(numbers);
        return (double) sum / numbers.length;
    }

     //Overloaded version of the calculateAverage method to calculate the average of every unique number.
    public static double calculateAverage(ArrayList<Integer> numbers) {
        int sum = calculateSum(numbers);
        return (double) sum / numbers.size();
    }
}