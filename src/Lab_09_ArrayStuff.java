import java.util.Random;
import java.util.Scanner;

public class Lab_09_ArrayStuff {

    public static void main(String[] args) {
        // ---------- Part 1 ----------
        // Task 1: declare array of length 100
        final int SIZE = 100;
        int[] dataPoints = new int[SIZE];

        // Task 2: fill array with random 1–100 (use java.util.Random, not Math.random)
        Random rnd = new Random();
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1; // 1..100 inclusive
        }

        // Task 3: display values on ONE line separated by " | "
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < dataPoints.length; i++) {
            line.append(dataPoints[i]);
            if (i < dataPoints.length - 1) line.append(" | ");
        }
        System.out.println(line);

        // Task 4: sum + average with clear sentences
        int sum = 0;
        for (int v : dataPoints) sum += v;
        double avg = sum / (double) dataPoints.length;
        System.out.printf(
                "The sum of the values in dataPoints is %d. The average of dataPoints is %.2f.%n",
                sum, avg);

        // ---------- Part 2: Linear scans ----------
        Scanner in = new Scanner(System.in);

        // Task 5: prompt for 1–100 using your SafeInput library
        // NOTE: Adjust the call to match your SafeInput signature.
        // Common signature: SafeInput.getRangedInt(Scanner pipe, String prompt, int low, int high)
        int userVal = SafeInput.getRangedInt(in, "Enter a value (1–100) to COUNT in the array:", 1, 100);

        // Task 6: count occurrences
        int count = 0;
        for (int v : dataPoints) if (v == userVal) count++;
        System.out.printf(
                "Your value %d was found %d time(s) in the dataPoints array.%n",
                userVal, count);

        // Task 7: prompt again and find FIRST index (short-circuit with break)
        int findVal = SafeInput.getRangedInt(in, "Enter a value (1–100) to FIND the first index of:", 1, 100);
        int firstPos = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == findVal) {
                firstPos = i;
                break;
            }
        }
        if (firstPos >= 0) {
            System.out.printf("The value %d was found at array index %d.%n", findVal, firstPos);
        } else {
            System.out.printf("The value %d was not found in the dataPoints array.%n", findVal);
        }

        // Task 8: scan for min and max
        int min = dataPoints[0];
        int max = dataPoints[0];
        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) min = dataPoints[i];
            if (dataPoints[i] > max) max = dataPoints[i];
        }
        System.out.printf("Minimum value in dataPoints: %d. Maximum value in dataPoints: %d.%n", min, max);

        // Task 9: static method getAverage(...) and call it
        System.out.printf("Average of dataPoints is: %.2f%n", getAverage(dataPoints));
    }

    // Task 9: Note the handout shows int[] in the signature; we implement that.
    public static double getAverage(int[] values) {
        if (values == null || values.length == 0) return Double.NaN;
        long sum = 0;
        for (int v : values) sum += v;
        return sum / (double) values.length;
    }
}