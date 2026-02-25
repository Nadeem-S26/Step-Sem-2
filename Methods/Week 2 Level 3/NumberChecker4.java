import java.util.Arrays;

public class NumberChecker4 {
    // Method to check if a number is a prime number
    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    // Method to check if a number is a neon number
    public static boolean isNeonNumber(int number) {
        int square = number * number;
        int sumOfDigits = 0;
        while (square > 0) {
            sumOfDigits += square % 10;
            square /= 10;
        }
        return sumOfDigits == number;
    }

    // Method to check if a number is a spy number
    public static boolean isSpyNumber(int number) {
        int sum = 0, product = 1;
        while (number > 0) {
            int digit = number % 10;
            sum += digit;
            product *= digit;
            number /= 10;
        }
        return sum == product;
    }

    // Method to check if a number is an automorphic number
    public static boolean isAutomorphicNumber(int number) {
        int square = number * number;
        return Integer.toString(square).endsWith(Integer.toString(number));
    }

    // Method to check if a number is a buzz number
    public static boolean isBuzzNumber(int number) {
        return number % 7 == 0 || number % 10 == 7;
    }

    public static void main(String[] args) {
        int number = 49; // Example number
        System.out.println("Number: " + number);

        // Check if the number is prime
        boolean isPrimeResult = isPrime(number);
        System.out.println("Is Prime: " + isPrimeResult);

        // Check if the number is neon
        boolean isNeonResult = isNeonNumber(number);
        System.out.println("Is Neon Number: " + isNeonResult);

        // Check if the number is spy
        boolean isSpyResult = isSpyNumber(number);
        System.out.println("Is Spy Number: " + isSpyResult);

        // Check if the number is automorphic
        boolean isAutomorphicResult = isAutomorphicNumber(number);
        System.out.println("Is Automorphic Number: " + isAutomorphicResult);

        // Check if the number is buzz
        boolean isBuzzResult = isBuzzNumber(number);
        System.out.println("Is Buzz Number: " + isBuzzResult);
    }
}
