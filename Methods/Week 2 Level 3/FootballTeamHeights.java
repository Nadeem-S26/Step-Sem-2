import java.util.Random;

public class FootballTeamHeights {
    // Method to calculate the sum of all elements in the array
    public static int calculateSum(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }
    // Method to calculate the mean height
    public static double calculateMean(int sum, int numElements) {
        return (double) sum / numElements;
    }

    // Method to find the shortest height
    public static int findShortest(int[] array) {
        int shortest = array[0];
        for (int num : array) {
            if (num < shortest) {
                shortest = num;
            }
        }
        return shortest;
    }
    // Method to find the tallest height
    public static int findTallest(int[] array) {
        int tallest = array[0];
        for (int num : array) {
            if (num > tallest) {
                tallest = num;
            }
        }
        return tallest;
    }
    public static void main(String[] args) {
        int[] heights = new int[11];
        Random random = new Random();

        // Generate random heights for 11 players in the range of 150 to 250 cm
        for (int i = 0; i < heights.length; i++) {
            heights[i] = random.nextInt(101) + 150; // random.nextInt(101) generates numbers between 0 and 100
        }

        // Calculate and display results
        int sum = calculateSum(heights);
        double mean = calculateMean(sum, heights.length);
        int shortest = findShortest(heights);
        int tallest = findTallest(heights);

        System.out.println("Heights of players (in cms): ");
        for (int height : heights) {
            System.out.print(height + " ");
        }
        System.out.println("\n\nSum of heights: " + sum);
        System.out.println("Mean height: " + mean);
        System.out.println("Shortest height: " + shortest);
        System.out.println("Tallest height: " + tallest);
    }
}